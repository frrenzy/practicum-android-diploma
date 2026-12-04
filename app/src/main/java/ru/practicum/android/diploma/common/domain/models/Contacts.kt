package ru.practicum.android.diploma.common.domain.models

import ru.practicum.android.diploma.common.data.Phone

data class Contacts(
    val id: String,
    val name: String,
    val email: String,
    val phones: List<Phone>,
)
