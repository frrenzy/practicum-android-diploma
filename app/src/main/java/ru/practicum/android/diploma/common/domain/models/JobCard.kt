package ru.practicum.android.diploma.common.domain.models

data class JobCard(
    val id: String,
    val name: String,
    val company: String?,
    val city: String?,
    val salary: Salary?,
    val logo: String?,
)
