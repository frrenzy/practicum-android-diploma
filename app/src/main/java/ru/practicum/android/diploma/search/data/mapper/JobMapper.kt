package ru.practicum.android.diploma.search.data.mapper

import ru.practicum.android.diploma.common.domain.models.Salary
import ru.practicum.android.diploma.search.data.dto.JobSearchResponse
import ru.practicum.android.diploma.search.data.dto.VacancyCard
import ru.practicum.android.diploma.search.domain.models.SearchJobCard
import ru.practicum.android.diploma.search.domain.models.SearchResult

fun VacancyCard.toDomain(): SearchJobCard {
    return SearchJobCard(
        id = id,
        name = name,
        company = company,
        city = city,
        salary = salary?.let {
            Salary(
                from = it.from,
                to = it.to,
                currency = it.currency,
            )
        },
        logo = logo,
    )
}

fun JobSearchResponse.toDomain(): SearchResult {
    return SearchResult(
        found = found,
        items = items.map { it.toDomain() },
        page = page,
        pages = pages,
    )
}
