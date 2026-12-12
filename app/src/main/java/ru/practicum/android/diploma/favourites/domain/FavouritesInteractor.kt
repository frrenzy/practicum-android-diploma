package ru.practicum.android.diploma.favourites.domain

import kotlinx.coroutines.flow.Flow
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.domain.models.JobDetail

interface FavouritesInteractor {
    fun getJobs(): Flow<List<JobCard>>
    fun getFavouriteJobIds(): Flow<List<String>>
    fun getJob(id: String): Flow<JobDetail?>
    suspend fun likeJob(job: JobDetail)
    suspend fun unlikeJob(job: JobDetail)
}
