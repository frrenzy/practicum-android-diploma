package ru.practicum.android.diploma.favourites.domain.impl

import ru.practicum.android.diploma.favourites.domain.FavouritesInteractor
import ru.practicum.android.diploma.favourites.domain.FavouritesRepository

class FavouritesInteractorImpl(private val repository: FavouritesRepository) : FavouritesInteractor {
    override fun getJobs() = repository.getFavouriteJobs()
}
