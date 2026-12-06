package ru.practicum.android.diploma.favourites.data

import kotlinx.coroutines.flow.map
import ru.practicum.android.diploma.common.data.converters.JobConverter
import ru.practicum.android.diploma.common.data.db.AppDatabase
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.favourites.domain.FavouritesRepository

class FavouritesRepositoryImpl(
    private val db: AppDatabase,
    private val converter: JobConverter
) :
    FavouritesRepository {
    override fun getFavouriteJobs() = db
        .favouriteJobsDao()
        .getJobs()
        .map { jobs -> jobs.map { converter.mapCard(it) } }

    override fun getFavouriteJobIds() = db
        .favouriteJobsDao()
        .getJobIds()

    override fun getJob(id: String) = db
        .favouriteJobsDao()
        .getJob(id).map { converter.map(it) }

    override suspend fun saveJob(job: JobDetail) = db
        .favouriteJobsDao()
        .addJob(converter.map(job))

    override suspend fun removeJob(job: JobDetail) = db
        .favouriteJobsDao()
        .removeJob(converter.map(job))
}
