package ru.practicum.android.diploma.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.search.domain.api.SearchInteractor

class SearchViewModel(
    private val searchInteractor: SearchInteractor,
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _state = MutableStateFlow<SearchState>(
        SearchState.Initial
    )
    val state = _state.asStateFlow()

    private var searchJob: Job? = null

    fun onSearchQueryChanged(query: String) {
        if (_searchQuery.value == query) return

        _searchQuery.value = query

        searchJob?.cancel()

        if (query.isBlank()) {
            _state.value = SearchState.Initial
            return
        }

        _state.value = SearchState.Waiting

        searchJob = viewModelScope.launch {
            delay(SEARCH_DEBOUNCE_DELAY)
            searchJobs(query.trim())
        }
    }

    fun clearSearch() {
        onSearchQueryChanged("")
    }

    private suspend fun searchJobs(query: String) {
        _state.value = SearchState.Loading

        val result = searchInteractor.searchJobs(query)

        currentCoroutineContext().ensureActive()

        _state.value = when (result) {
            is NetworkResource.Success -> {
                val searchResult = result.data

                if (searchResult.items.isEmpty()) {
                    SearchState.Empty
                } else {
                    SearchState.Content(
                        jobs = searchResult.items,
                        found = searchResult.found,
                    )
                }
            }

            is NetworkResource.NetworkError -> SearchState.NoInternet

            is NetworkResource.Error -> SearchState.ServerError
        }
    }

    companion object {
        private const val SEARCH_DEBOUNCE_DELAY = 2000L
    }
}
