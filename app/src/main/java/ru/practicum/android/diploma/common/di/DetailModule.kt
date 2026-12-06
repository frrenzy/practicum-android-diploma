package ru.practicum.android.diploma.common.di

import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import ru.practicum.android.diploma.details.data.DetailRepositoryImpl
import ru.practicum.android.diploma.details.data.ExternalNavigatorImpl
import ru.practicum.android.diploma.details.data.network.NetworkConverter
import ru.practicum.android.diploma.details.domain.DetailInteractor
import ru.practicum.android.diploma.details.domain.DetailRepository
import ru.practicum.android.diploma.details.domain.ExternalNavigator
import ru.practicum.android.diploma.details.domain.SharingInteractor
import ru.practicum.android.diploma.details.domain.impl.DetailInteractorImpl
import ru.practicum.android.diploma.details.domain.impl.SharingInteractorImpl
import ru.practicum.android.diploma.details.presentation.DetailViewModel

val detailModule = module {
    single {
        NetworkConverter
    }

    single<DetailRepository> {
        DetailRepositoryImpl(get(), get())
    }

    single<DetailInteractor> {
        DetailInteractorImpl(get())
    }

    single<ExternalNavigator> {
        ExternalNavigatorImpl(androidContext())
    }

    single<SharingInteractor> {
        SharingInteractorImpl(get())
    }

    viewModel {
        DetailViewModel(get(), get())
    }
}
