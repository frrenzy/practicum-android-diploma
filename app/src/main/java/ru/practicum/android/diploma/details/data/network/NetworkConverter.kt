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
import ru.practicum.android.diploma.common.data.FilterArea as AreaDto

fun AreaDto.toDomain(): FilterArea = FilterArea(
    id = id,
    name = name,
    parentId = parentId,
    areas = areas.map { it.toDomain() }
)

object NetworkConverter {
    fun from(dto: JobDetailDto) =
        with(dto) {
            JobDetail(
                id = id,
                name = name,
                description = description,
                salary = salary?.let { Salary(from = it.from, to = it.to, currency = it.currency) },
                address = address?.let {
                    Address(
                        id = it.id,
                        city = it.city,
                        street = it.street,
                        building = it.building,
                        raw = it.raw,
                    )
                },
                experience = experience?.let {
                    Experience(
                        id = it.id,
                        name = it.name,
                    )
                },
                schedule = schedule?.let {
                    Schedule(
                        id = it.id,
                        name = it.name,
                    )
                },
                employment = employment?.let {
                    Employment(
                        id = it.id,
                        name = it.name,
                    )
                },
                contacts = contacts?.let {
                    Contacts(
                        id = it.id,
                        name = it.name,
                        email = it.email,
                        phones = it.phones.map { phone -> Phone(comment = phone.comment, formatted = phone.formatted) },
                    )
                },
                employer = employer.let {
                    Employer(
                        id = it.id,
                        name = it.name,
                        logo = it.logo,
                    )
                },
                area = area.toDomain(),
                skills = skills,
                url = url,
                industry = industry.let {
                    FilterIndustry(
                        id = it.id,
                        name = it.name,
                    )
                },
            )
        }
}
