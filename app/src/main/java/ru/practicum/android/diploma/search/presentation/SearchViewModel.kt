package ru.practicum.android.diploma.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.search.domain.api.FilterInteractor
import ru.practicum.android.diploma.search.domain.api.SearchInteractor
import ru.practicum.android.diploma.search.domain.models.SearchFilters
import kotlin.time.Duration.Companion.milliseconds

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

    private val _filters = MutableStateFlow(SearchFilters())
    val filters = _filters.asStateFlow()

    private val _paginationError = MutableSharedFlow<PaginationError>()
    val paginationError = _paginationError.asSharedFlow()

    private var appliedFilters = SearchFilters()

    private var searchJob: Job? = null
    private var nextPageJob: Job? = null

    private var currentPage = 0
    private var maxPages = 0
    private var isNextPageLoading = false

    private val vacanciesList = mutableListOf<JobCard>()

    fun loadFilters() {
        _filters.value = filterInteractor.getFilters()
    }

    fun onSearchQueryChanged(query: String) {
        if (_searchQuery.value == query) return

        _searchQuery.value = query

        searchJob?.cancel()
        resetPagination()

        if (query.isBlank()) {
            _state.value = SearchState.Initial
            return
        }

        appliedFilters = _filters.value

        _state.value = SearchState.Waiting

        searchJob = viewModelScope.launch {
            delay(SEARCH_DEBOUNCE_DELAY.milliseconds)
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
        resetPagination()

        appliedFilters = _filters.value

        _state.value = SearchState.Loading

        searchJob = viewModelScope.launch {
            searchJobs(query)
        }
    }

    private fun updateFilters(filters: SearchFilters) {
        filterInteractor.saveFilters(filters)
        _filters.value = filters
    }

    private fun resetPagination() {
        nextPageJob?.cancel()
        nextPageJob = null

        currentPage = 0
        maxPages = 0
        isNextPageLoading = false

        vacanciesList.clear()
    }

    private suspend fun searchJobs(query: String) {
        _state.value = SearchState.Loading

        val filters = appliedFilters

        val result = withContext(Dispatchers.IO) {
            searchInteractor.searchJobs(
                text = query,
                filters = filters,
                page = FIRST_PAGE,
            )
        }

        currentCoroutineContext().ensureActive()

        _state.value = when (result) {
            is NetworkResource.Success -> {
                val searchResult = result.data

                currentPage = searchResult.page
                maxPages = searchResult.pages

                vacanciesList.clear()
                vacanciesList.addAll(
                    searchResult.items.distinctBy { it.id }
                )

                if (vacanciesList.isEmpty()) {
                    SearchState.Empty
                } else {
                    SearchState.Content(
                        jobs = vacanciesList.toList(),
                        found = searchResult.found,
                        hasNextPage = currentPage < maxPages,
                    )
                }
            }

            is NetworkResource.NetworkError -> SearchState.NoInternet

            is NetworkResource.Error -> SearchState.ServerError
        }
    }

    fun loadNextPage() {
        val content = _state.value as? SearchState.Content ?: return

        if (isNextPageLoading || currentPage >= maxPages) return

        val query = _searchQuery.value.trim()
        val nextPage = currentPage + 1

        isNextPageLoading = true

        _state.value = content.copy(
            isNextPageLoading = true
        )

        nextPageJob = getNextPageJob(query, nextPage, content)
    }

    private fun getNextPageJob(
        query: String,
        nextPage: Int,
        content: SearchState.Content,
    ) = viewModelScope.launch {
        val filters = appliedFilters

        val result = withContext(Dispatchers.IO) {
            searchInteractor.searchJobs(
                text = query,
                filters = filters,
                page = nextPage,
            )
        }

        currentCoroutineContext().ensureActive()

        isNextPageLoading = false

        when (result) {
            is NetworkResource.Success -> {
                val searchResult = result.data

                if (searchResult.page == nextPage) {
                    currentPage = searchResult.page
                    maxPages = searchResult.pages

                    val existingIds = vacanciesList
                        .map { it.id }
                        .toMutableSet()

                    val newJobs = searchResult.items.filter {
                        existingIds.add(it.id)
                    }

                    vacanciesList.addAll(newJobs)

                    _state.value = SearchState.Content(
                        jobs = vacanciesList.toList(),
                        found = searchResult.found,
                        isNextPageLoading = false,
                        hasNextPage = currentPage < maxPages,
                    )
                } else {
                    handlePaginationError(
                        content = content,
                        error = PaginationError.SERVER_ERROR,
                    )
                }
            }

            is NetworkResource.NetworkError -> {
                handlePaginationError(
                    content = content,
                    error = PaginationError.NO_INTERNET,
                )
            }

            is NetworkResource.Error -> {
                handlePaginationError(
                    content = content,
                    error = PaginationError.SERVER_ERROR,
                )
            }
        }
    }

    private suspend fun handlePaginationError(
        content: SearchState.Content,
        error: PaginationError,
    ) {
        _state.value = content.copy(
            isNextPageLoading = false
        )

        _paginationError.emit(error)
    }

    companion object {
        private const val SEARCH_DEBOUNCE_DELAY = 2000L
        private const val FIRST_PAGE = 1
    }
}
