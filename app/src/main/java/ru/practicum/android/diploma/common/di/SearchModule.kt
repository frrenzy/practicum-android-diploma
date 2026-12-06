package ru.practicum.android.diploma.common.di

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.practicum.android.diploma.BuildConfig
import ru.practicum.android.diploma.common.util.InternetConnectionService
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.impl.FilterRepositoryImpl
import ru.practicum.android.diploma.search.data.impl.SearchRepositoryImpl
import ru.practicum.android.diploma.search.data.network.RetrofitNetworkClient
import ru.practicum.android.diploma.search.data.network.VacanciesAPIService
import ru.practicum.android.diploma.search.domain.api.FilterInteractor
import ru.practicum.android.diploma.search.domain.api.FilterRepository
import ru.practicum.android.diploma.search.domain.api.SearchInteractor
import ru.practicum.android.diploma.search.domain.api.SearchRepository
import ru.practicum.android.diploma.search.domain.impl.FilterInteractorImpl
import ru.practicum.android.diploma.search.domain.impl.SearchInteractorImpl
import ru.practicum.android.diploma.search.presentation.SearchViewModel

private const val TRACK_SERVICE_BASE_URL = "https://android-diploma.education-services.ru"
private const val AUTH_HEADER = "Authorization"

val searchModule = module {
    single {
        InternetConnectionService(androidContext())
    }

    single {
        OkHttpClient.Builder().addInterceptor { chain ->
            val requestWithAuth = chain.request()
                .newBuilder()
                .header(AUTH_HEADER, "Bearer ${BuildConfig.API_ACCESS_TOKEN}")
                .build()
            chain.proceed(requestWithAuth)
        }.addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
                redactHeader(AUTH_HEADER)
            }
        )
            .build()
    }

    single<VacanciesAPIService> {
        Retrofit
            .Builder()
            .baseUrl(TRACK_SERVICE_BASE_URL)
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(VacanciesAPIService::class.java)
    }

    single<NetworkClient> {
        RetrofitNetworkClient(get(), get())
    }

    single<SearchRepository> {
        SearchRepositoryImpl(get())
    }

    single<SearchInteractor> {
        SearchInteractorImpl(get())
    }

    single<FilterRepository> {
        FilterRepositoryImpl(get())
    }

    single<FilterInteractor> {
        FilterInteractorImpl(get())
    }

    viewModel {
        SearchViewModel(get(), get())
    }
}
