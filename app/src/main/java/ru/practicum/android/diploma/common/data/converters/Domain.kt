package ru.practicum.android.diploma.common.data.converters

import ru.practicum.android.diploma.common.domain.models.Address
import ru.practicum.android.diploma.common.domain.models.Contacts
import ru.practicum.android.diploma.common.domain.models.Employer
import ru.practicum.android.diploma.common.domain.models.Employment
import ru.practicum.android.diploma.common.domain.models.Experience
import ru.practicum.android.diploma.common.domain.models.FilterArea
import ru.practicum.android.diploma.common.domain.models.FilterIndustry
import ru.practicum.android.diploma.common.domain.models.Phone
import ru.practicum.android.diploma.common.domain.models.Salary
import ru.practicum.android.diploma.common.domain.models.Schedule
import ru.practicum.android.diploma.common.data.Address as AddressDto
import ru.practicum.android.diploma.common.data.Contacts as ContactsDto
import ru.practicum.android.diploma.common.data.Employer as EmployerDto
import ru.practicum.android.diploma.common.data.Employment as EmploymentDto
import ru.practicum.android.diploma.common.data.Experience as ExperienceDto
import ru.practicum.android.diploma.common.data.FilterArea as AreaDto
import ru.practicum.android.diploma.common.data.FilterIndustry as IndustryDto
import ru.practicum.android.diploma.common.data.Phone as PhoneDto
import ru.practicum.android.diploma.common.data.Salary as SalaryDto
import ru.practicum.android.diploma.common.data.Schedule as ScheduleDto

fun FilterArea.fromDomain(): AreaDto = AreaDto(
    id = id,
    name = name,
    parentId = parentId,
    areas = areas.map { it.fromDomain() },
)

fun Address?.fromDomain(): AddressDto? = this?.let {
    AddressDto(
        id = id,
        city = city,
        street = street,
        building = building,
        raw = raw,
    )
}

fun Salary?.fromDomain(): SalaryDto? = this?.let {
    SalaryDto(
        from = from,
        to = to,
        currency = currency,
    )
}

fun Experience?.fromDomain(): ExperienceDto? = this?.let {
    ExperienceDto(
        id = id,
        name = name,
    )
}

fun Phone.fromDomain(): PhoneDto = PhoneDto(
    comment = comment,
    formatted = formatted,
)

fun Contacts?.fromDomain(): ContactsDto? = this?.let {
    ContactsDto(
        id = id,
        name = name,
        email = email,
        phones = phones.map { it.fromDomain() },
    )
}

fun Employment?.fromDomain(): EmploymentDto? = this?.let {
    EmploymentDto(
        id = id,
        name = name,
    )
}

fun Schedule?.fromDomain(): ScheduleDto? = this?.let {
    ScheduleDto(
        id = id,
        name = name,
    )
}

fun Employer.fromDomain(): EmployerDto = EmployerDto(
    id = id,
    name = name,
    logo = logo,
)

fun FilterIndustry.fromDomain(): IndustryDto = IndustryDto(
    id = id,
    name = name,
)
