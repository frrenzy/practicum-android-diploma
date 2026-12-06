package ru.practicum.android.diploma.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.practicum.android.diploma.common.domain.models.JobCard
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

    private val _paginationError = MutableSharedFlow<Unit>()
    val paginationError = _paginationError.asSharedFlow()

    private var searchJob: Job? = null
    private var nextPageJob: Job? = null

    private var currentPage = 0
    private var maxPages = 0
    private var isNextPageLoading = false

    private val vacanciesList = mutableListOf<JobCard>()

    fun onSearchQueryChanged(query: String) {
        if (_searchQuery.value == query) return

        _searchQuery.value = query

        searchJob?.cancel()
        resetPagination()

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

        val result = searchInteractor.searchJobs(
            text = query,
            page = FIRST_PAGE,
        )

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

        nextPageJob = viewModelScope.launch {
            val result = searchInteractor.searchJobs(
                text = query,
                page = nextPage,
            )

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
                        handlePaginationError(content)
                    }
                }

                is NetworkResource.NetworkError,
                is NetworkResource.Error -> {
                    handlePaginationError(content)
                }
            }
        }
    }

    private suspend fun handlePaginationError(
        content: SearchState.Content
    ) {
        _state.value = content.copy(
            isNextPageLoading = false
        )

        _paginationError.emit(Unit)
    }

    companion object {
        private const val SEARCH_DEBOUNCE_DELAY = 2000L
        private const val FIRST_PAGE = 1
    }
}
