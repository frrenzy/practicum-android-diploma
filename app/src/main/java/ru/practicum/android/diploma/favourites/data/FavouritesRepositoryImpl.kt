package ru.practicum.android.diploma.favourites.data

import ru.practicum.android.diploma.common.data.converters.JobConverter
import ru.practicum.android.diploma.common.data.db.AppDatabase
import ru.practicum.android.diploma.favourites.domain.FavouritesRepository

class FavouritesRepositoryImpl(
    private val db: AppDatabase,
    private val converter: JobConverter
) :
    FavouritesRepository {
    override fun getFavouriteJobs() = db
        .favouriteJobsDao()
        .getJobs()
        .map { converter.mapCard(it) }
}
