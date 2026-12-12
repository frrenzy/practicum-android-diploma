package ru.practicum.android.diploma.favourites.data

import kotlinx.coroutines.flow.map
import ru.practicum.android.diploma.common.data.converters.JobConverter
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.util.asDbResult
import ru.practicum.android.diploma.favourites.data.db.dao.FavouriteJobsDao
import ru.practicum.android.diploma.favourites.domain.FavouritesRepository

class FavouritesRepositoryImpl(
    private val dao: FavouriteJobsDao,
    private val converter: JobConverter
) :
    FavouritesRepository {
    override fun getFavouriteJobs() = dao
        .getJobs()
        .map { jobs -> jobs.map { converter.mapCard(it) } }
        .asDbResult()

    override fun getFavouriteJobIds() = dao.getJobIds()

    override fun getJob(id: String) = dao
        .getJob(id)
        .map { converter.map(it) }

    override suspend fun saveJob(job: JobDetail) = dao.addJob(converter.map(job))

    override suspend fun removeJob(job: JobDetail) = dao.removeJob(converter.map(job))
}
