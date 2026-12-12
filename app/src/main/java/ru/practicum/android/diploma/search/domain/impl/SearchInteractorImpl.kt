package ru.practicum.android.diploma.search.domain.impl

import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.search.domain.api.SearchInteractor
import ru.practicum.android.diploma.search.domain.api.SearchRepository
import ru.practicum.android.diploma.search.domain.models.SearchFilters
import ru.practicum.android.diploma.search.domain.models.SearchResult

class SearchInteractorImpl(
    private val repository: SearchRepository,
) : SearchInteractor {

    override suspend fun searchJobs(
        text: String,
        filters: SearchFilters,
        page: Int,
    ): NetworkResource<SearchResult> {
        return repository.searchJobs(
            text = text,
            filters = filters,
            page = page,
        )
    }
}