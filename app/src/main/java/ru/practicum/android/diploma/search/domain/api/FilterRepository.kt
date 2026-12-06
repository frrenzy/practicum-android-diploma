package ru.practicum.android.diploma.search.domain.api

import ru.practicum.android.diploma.search.domain.models.SearchFilters

interface FilterRepository {

    fun getFilters(): SearchFilters

    fun saveFilters(filters: SearchFilters)

    fun clearFilters()
}
