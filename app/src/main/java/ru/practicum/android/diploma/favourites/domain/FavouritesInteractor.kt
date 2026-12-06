package ru.practicum.android.diploma.favourites.domain

import ru.practicum.android.diploma.common.domain.models.JobCard

interface FavouritesInteractor {
    fun getJobs(): List<JobCard>
}
