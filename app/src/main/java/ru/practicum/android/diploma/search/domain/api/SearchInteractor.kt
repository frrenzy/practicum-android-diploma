package ru.practicum.android.diploma.search.domain.api

import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.search.domain.models.SearchFilters
import ru.practicum.android.diploma.search.domain.models.SearchResult

interface SearchInteractor {

    suspend fun searchJobs(
        text: String,
        filters: SearchFilters = SearchFilters(),
        page: Int = 1,
    ): NetworkResource<SearchResult>
}
