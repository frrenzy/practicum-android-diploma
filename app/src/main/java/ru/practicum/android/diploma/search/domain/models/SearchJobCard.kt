package ru.practicum.android.diploma.search.domain.models

import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.domain.models.Salary

data class SearchJobCard(
    override val id: String,
    override val name: String,
    override val company: String?,
    override val city: String?,
    override val salary: Salary?,
    override val logo: String?,
) : JobCard
