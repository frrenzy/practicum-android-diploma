package ru.practicum.android.diploma.favourites.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.util.DbResult
import ru.practicum.android.diploma.favourites.domain.FavouritesInteractor

class FavouritesViewModel(private val interactor: FavouritesInteractor) : ViewModel() {
    private val _state = MutableStateFlow<State>(State.Loading)
    val state = _state.asStateFlow()

    private val _error = MutableSharedFlow<Unit>()
    val error = _error.asSharedFlow()

    fun load() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                interactor.getJobs().collect {
                    _state.value = when (it) {
                        is DbResult.Error -> State.Error
                        is DbResult.Success if it.data.isEmpty() -> State.Empty
                        else -> State.Data((it as DbResult.Success).data)
                    }

                    if (it is DbResult.Error) {
                        _error.emit(Unit)
                    }
                }
            }
        }
    }

    sealed interface State {
        data class Data(val jobs: List<JobCard>) : State
        object Loading : State
        object Empty : State
        object Error : State
    }
}
