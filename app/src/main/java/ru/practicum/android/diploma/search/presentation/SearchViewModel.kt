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
import ru.practicum.android.diploma.search.domain.api.FilterInteractor
import ru.practicum.android.diploma.search.domain.api.SearchInteractor
import ru.practicum.android.diploma.search.domain.models.SearchFilters

class SearchViewModel(
    private val searchInteractor: SearchInteractor,
    private val filterInteractor: FilterInteractor,
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _state = MutableStateFlow<SearchState>(
        SearchState.Initial
    )
    val state = _state.asStateFlow()

    private val _filters = MutableStateFlow(
        filterInteractor.getFilters()
    )
    val filters = _filters.asStateFlow()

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

    fun onSalaryChanged(value: String) {
        if (value.any { it !in '0'..'9' }) return

        val salary = value.toIntOrNull()

        if (value.isNotEmpty() && salary == null) return

        updateFilters(
            _filters.value.copy(
                salary = salary,
            )
        )
    }

    fun onOnlyWithSalaryChanged(checked: Boolean) {
        updateFilters(
            _filters.value.copy(
                onlyWithSalary = checked,
            )
        )
    }

    fun clearSalary() {
        onSalaryChanged("")
    }

    fun resetFilters() {
        filterInteractor.clearFilters()
        _filters.value = SearchFilters()
    }

    fun applyFilters() {
        val query = _searchQuery.value.trim()

        if (query.isBlank()) return

        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            searchJobs(query)
        }
    }

    private fun updateFilters(filters: SearchFilters) {
        filterInteractor.saveFilters(filters)
        _filters.value = filters
    }

    private suspend fun searchJobs(query: String) {
        _state.value = SearchState.Loading

        val result = searchInteractor.searchJobs(
            text = query,
            filters = _filters.value,
        )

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
