package ru.practicum.android.diploma.search.data.dto

data class JobSearchRequest(
    val salary: Int? = null,
    val onlyWithSalary: Boolean? = null,
    val text: String? = null,
    val page: Int = 1,
)
