package ru.practicum.android.diploma.common.data.converters

import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.favourites.data.db.entities.JobEntity
import ru.practicum.android.diploma.favourites.domain.models.FavouriteJobCard
import ru.practicum.android.diploma.search.data.dto.JobDetailDto

object JobConverter {
    fun map(dto: JobDetailDto) =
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


    fun map(entity: JobEntity) = with(entity) {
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

    fun mapCard(entity: JobEntity) = with(entity) {
        FavouriteJobCard(
            id = id,
            name = name,
            company = employer.name,
            city = area.name,
            salary = salary.toDomain(),
            logo = employer.logo
        )
    }

    fun map(model: JobDetail) = with(model) {
        JobEntity(
            id = id,
            name = name,
            description = description,
            salary = salary.fromDomain(),
            address = address.fromDomain(),
            experience = experience.fromDomain(),
            schedule = schedule.fromDomain(),
            employment = employment.fromDomain(),
            contacts = contacts.fromDomain(),
            employer = employer.fromDomain(),
            area = area.fromDomain(),
            skills = skills,
            url = url,
            industry = industry.fromDomain(),
        )
    }
}
