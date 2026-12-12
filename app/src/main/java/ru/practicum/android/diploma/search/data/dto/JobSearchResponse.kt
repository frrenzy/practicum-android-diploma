package ru.practicum.android.diploma.search.data.dto

import ru.practicum.android.diploma.common.util.Response

data class JobSearchResponse(
    val found: Int,
    val pages: Int,
    val page: Int,
    val items: List<VacancyCard>,
) : Response()
