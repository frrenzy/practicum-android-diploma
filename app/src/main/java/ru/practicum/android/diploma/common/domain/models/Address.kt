package ru.practicum.android.diploma.common.domain.models

data class Address(
    val id: String,
    val city: String,
    val street: String,
    val building: String,
    val raw: String,
)
