package ru.practicum.android.diploma.common.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.practicum.android.diploma.common.util.InternetConnectionService
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.network.RetrofitNetworkClient
import ru.practicum.android.diploma.search.data.network.VacanciesAPIService

private const val TRACK_SERVICE_BASE_URL = "https://android-diploma.education-services.ru"

val searchModule = module {
    single {
        InternetConnectionService(androidContext())
    }

    single<VacanciesAPIService> {
        Retrofit
            .Builder()
            .baseUrl(TRACK_SERVICE_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(VacanciesAPIService::class.java)
    }

    single<NetworkClient> {
        RetrofitNetworkClient(get(), get())
    }
}
