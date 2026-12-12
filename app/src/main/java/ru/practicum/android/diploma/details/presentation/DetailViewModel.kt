package ru.practicum.android.diploma.details.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.details.domain.DetailInteractor
import ru.practicum.android.diploma.details.domain.SearchResult
import ru.practicum.android.diploma.details.domain.SharingInteractor
import ru.practicum.android.diploma.favourites.domain.FavouritesInteractor

class DetailViewModel(
    private val interactor: DetailInteractor,
    private val sharingInteractor: SharingInteractor,
    private val favouritesInteractor: FavouritesInteractor,
) :
    ViewModel() {
    private val _job = MutableStateFlow<State>(State.Loading)
    val job = _job.asStateFlow()

    private val _isLiked = MutableStateFlow(false)
    val isLiked = _isLiked.asStateFlow()

    fun load(jobId: String) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                _job.value = State.Loading

                favouritesInteractor.getJob(jobId).collect {
                    if (it != null) {
                        _job.value = State.Data(it)
                        _isLiked.value = true
                    } else {
                        val networkJobResource = interactor.getDetail(jobId)

                        _job.value = when (networkJobResource) {
                            is SearchResult.Success -> State.Data(
                                networkJobResource.job
                            )

                            is SearchResult.Error -> State.Error
                        }
                        _isLiked.value = false
                    }
                }
            }
        }

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                favouritesInteractor.getFavouriteJobIds().collect {
                    if (_job.value is State.Data) {
                        _isLiked.value = it.contains((_job.value as State.Data).job.id)
                    }
                }
            }
        }
    }

    fun shareJob(url: String) {
        sharingInteractor.shareJob(url)
    }

    fun openEmail(address: String) {
        sharingInteractor.openEmail(arrayOf(address))
    }

    fun openPhone(phone: String) {
        sharingInteractor.openPhone(phone)
    }

    fun onLike() {
        if (_job.value !is State.Data) return

        val job = (_job.value as State.Data).job

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                when (_isLiked.value) {
                    true -> favouritesInteractor.unlikeJob(job)
                    false -> favouritesInteractor.likeJob(job)
                }
            }
        }
    }

    sealed interface State {
        data class Data(val job: JobDetail) : State
        object Loading : State
        object Error : State
    }
}
