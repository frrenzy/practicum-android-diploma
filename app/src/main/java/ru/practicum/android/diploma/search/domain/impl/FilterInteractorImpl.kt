package ru.practicum.android.diploma.search.domain.impl

import ru.practicum.android.diploma.search.domain.api.FilterInteractor
import ru.practicum.android.diploma.search.domain.api.FilterRepository
import ru.practicum.android.diploma.search.domain.models.SearchFilters

class FilterInteractorImpl(
    private val repository: FilterRepository,
) : FilterInteractor {

    override fun getFilters(): SearchFilters {
        return repository.getFilters()
    }

    override fun saveFilters(filters: SearchFilters) {
        repository.saveFilters(filters)
    }

    override fun clearFilters() {
        repository.clearFilters()
    }
}
