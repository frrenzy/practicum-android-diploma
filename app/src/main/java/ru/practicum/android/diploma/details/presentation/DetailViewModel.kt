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

class DetailViewModel(
    private val interactor: DetailInteractor,
    private val sharingInteractor: SharingInteractor
) :
    ViewModel() {
    private val _job = MutableStateFlow<State>(State.Loading)
    val job = _job.asStateFlow()

    fun load(jobId: String) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                _job.value = State.Loading

                val resource = interactor.getDetail(jobId)
                _job.value = when (resource) {
                    is SearchResult.Success -> State.Data(resource.job)
                    is SearchResult.Error -> State.Error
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

    sealed interface State {
        data class Data(val job: JobDetail) : State
        object Loading : State
        object Error : State
    }
}
