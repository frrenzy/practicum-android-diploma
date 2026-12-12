package ru.practicum.android.diploma.search.presentation

import ru.practicum.android.diploma.common.domain.models.JobCard

sealed interface SearchState {

    data object Initial : SearchState

    data object Waiting : SearchState

    data object Loading : SearchState

    data class Content(
        val jobs: List<JobCard>,
        val found: Int,
        val isNextPageLoading: Boolean = false,
        val hasNextPage: Boolean = false,
    ) : SearchState

    data object Empty : SearchState

    data object NoInternet : SearchState

    data object ServerError : SearchState
}
