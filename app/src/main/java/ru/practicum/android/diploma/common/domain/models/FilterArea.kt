package ru.practicum.android.diploma.common.domain.models

import ru.practicum.android.diploma.common.data.FilterArea

data class FilterArea(
    val id: Int,
    val name: String,
    val parentId: Int,
    val areas: List<FilterArea>,
)
