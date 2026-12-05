package ru.practicum.android.diploma.details.data.network

import ru.practicum.android.diploma.common.domain.models.Address
import ru.practicum.android.diploma.common.domain.models.Contacts
import ru.practicum.android.diploma.common.domain.models.Employer
import ru.practicum.android.diploma.common.domain.models.Employment
import ru.practicum.android.diploma.common.domain.models.Experience
import ru.practicum.android.diploma.common.domain.models.FilterArea
import ru.practicum.android.diploma.common.domain.models.FilterIndustry
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.domain.models.Phone
import ru.practicum.android.diploma.common.domain.models.Salary
import ru.practicum.android.diploma.common.domain.models.Schedule
import ru.practicum.android.diploma.search.data.dto.JobDetailDto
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

fun AreaDto.toDomain(): FilterArea = FilterArea(
    id = id,
    name = name,
    parentId = parentId,
    areas = areas.map { it.toDomain() },
)

fun AddressDto?.toDomain(): Address? = this?.let {
    Address(
        id = id,
        city = city,
        street = street,
        building = building,
        raw = raw,
    )
}

fun SalaryDto?.toDomain(): Salary? = this?.let {
    Salary(
        from = from,
        to = to,
        currency = currency,
    )
}

fun ExperienceDto?.toDomain(): Experience? = this?.let {
    Experience(
        id = id,
        name = name,
    )
}

fun PhoneDto.toDomain(): Phone = Phone(
    comment = comment,
    formatted = formatted,
)

fun ContactsDto?.toDomain(): Contacts? = this?.let {
    Contacts(
        id = id,
        name = name,
        email = email,
        phones = phones.map { it.toDomain() },
    )
}

fun EmploymentDto?.toDomain(): Employment? = this?.let {
    Employment(
        id = id,
        name = name,
    )
}

fun ScheduleDto?.toDomain(): Schedule? = this?.let {
    Schedule(
        id = id,
        name = name,
    )
}

fun EmployerDto.toDomain(): Employer = Employer(
    id = id,
    name = name,
    logo = logo,
)

fun IndustryDto.toDomain(): FilterIndustry = FilterIndustry(
    id = id,
    name = name,
)

object NetworkConverter {
    fun from(dto: JobDetailDto) =
        with(dto) {
            JobDetail(
                id = id,
                name = name,
                description = description,
                salary = salary.toDomain(),
                address = address.toDomain(),
                experience = experience.toDomain(),
                schedule = schedule.toDomain(),
                employment = employment.toDomain(),
                contacts = contacts.toDomain(),
                employer = employer.toDomain(),
                area = area.toDomain(),
                skills = skills,
                url = url,
                industry = industry.toDomain(),
            )
        }
}
