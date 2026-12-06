package ru.practicum.android.diploma.favourites.domain.impl

import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.favourites.domain.FavouritesInteractor
import ru.practicum.android.diploma.favourites.domain.FavouritesRepository

class FavouritesInteractorImpl(private val repository: FavouritesRepository) : FavouritesInteractor {
    override fun getJobs() = repository.getFavouriteJobs()
    override fun getFavouriteJobIds() = repository.getFavouriteJobIds()
    override fun getJob(id: String) = repository.getJob(id)
    override suspend fun likeJob(job: JobDetail) = repository.saveJob(job)
    override suspend fun unlikeJob(job: JobDetail) = repository.removeJob(job)
}
