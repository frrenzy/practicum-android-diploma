package ru.practicum.android.diploma.search.domain.api

import ru.practicum.android.diploma.search.domain.models.SearchFilters

interface FilterInteractor {

    fun getFilters(): SearchFilters

    fun saveFilters(filters: SearchFilters)

    fun clearFilters()
}
