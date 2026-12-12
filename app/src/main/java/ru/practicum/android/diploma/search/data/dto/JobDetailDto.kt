package ru.practicum.android.diploma.search.data.dto

import ru.practicum.android.diploma.common.data.Address
import ru.practicum.android.diploma.common.data.Contacts
import ru.practicum.android.diploma.common.data.Employer
import ru.practicum.android.diploma.common.data.Employment
import ru.practicum.android.diploma.common.data.Experience
import ru.practicum.android.diploma.common.data.FilterArea
import ru.practicum.android.diploma.common.data.FilterIndustry
import ru.practicum.android.diploma.common.data.Salary
import ru.practicum.android.diploma.common.data.Schedule
import ru.practicum.android.diploma.common.util.Response

data class JobDetailDto(
    val id: String,
    val name: String,
    val description: String,
    val salary: Salary?,
    val address: Address?,
    val experience: Experience?,
    val schedule: Schedule?,
    val employment: Employment?,
    val contacts: Contacts?,
    val employer: Employer,
    val area: FilterArea,
    val skills: List<String>,
    val url: String,
    val industry: FilterIndustry,
) : Response()
