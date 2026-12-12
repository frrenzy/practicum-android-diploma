package ru.practicum.android.diploma.search.domain.models

import ru.practicum.android.diploma.common.domain.models.JobCard

data class SearchResult(
    val found: Int,
    val items: List<JobCard>,
    val page: Int,
    val pages: Int,
)
