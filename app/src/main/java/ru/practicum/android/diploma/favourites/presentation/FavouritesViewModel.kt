package ru.practicum.android.diploma.favourites.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.favourites.domain.FavouritesInteractor

class FavouritesViewModel(private val interactor: FavouritesInteractor) : ViewModel() {
    private val _state = MutableStateFlow<State>(State.Loading)
    val state = _state.asStateFlow()

    fun load() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                interactor.getJobs().collect {
                    _state.value = if (it.isEmpty()) {
                        State.Empty
                    } else {
                        State.Data(it)
                    }
                }
            }
        }
    }

    sealed interface State {
        data class Data(val jobs: List<JobCard>) : State
        object Loading : State
        object Empty : State
    }
}
