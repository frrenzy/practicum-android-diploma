package ru.practicum.android.diploma.common.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import ru.practicum.android.diploma.common.data.db.AppDatabase
import ru.practicum.android.diploma.favourites.data.FavouritesRepositoryImpl
import ru.practicum.android.diploma.favourites.domain.FavouritesInteractor
import ru.practicum.android.diploma.favourites.domain.FavouritesRepository
import ru.practicum.android.diploma.favourites.domain.impl.FavouritesInteractorImpl
import ru.practicum.android.diploma.favourites.presentation.FavouritesViewModel

val favouritesModule = module {
    single {
        get<AppDatabase>().favouriteJobsDao()
    }

    single<FavouritesRepository> {
        FavouritesRepositoryImpl(get(), get())
    }

    single<FavouritesInteractor> {
        FavouritesInteractorImpl(get())
    }

    viewModel {
        FavouritesViewModel(get())
    }
}
