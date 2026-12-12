package ru.practicum.android.diploma.search.domain.models

data class SearchFilters(
    val salary: Int? = null,
    val onlyWithSalary: Boolean = false,
) {
    val hasFilters: Boolean
        get() = salary != null || onlyWithSalary
}
