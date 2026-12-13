package ru.practicum.android.diploma.favourites.domain

import kotlinx.coroutines.flow.Flow
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.util.DbResult

interface FavouritesRepository {
    fun getFavouriteJobs(): Flow<DbResult<List<JobCard>>>
    fun getFavouriteJobIds(): Flow<List<String>>
    fun getJob(id: String): Flow<JobDetail?>
    suspend fun saveJob(job: JobDetail)
    suspend fun removeJob(job: JobDetail)
}
