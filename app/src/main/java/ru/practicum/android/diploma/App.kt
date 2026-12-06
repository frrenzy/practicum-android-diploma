package ru.practicum.android.diploma

import android.app.Application
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.svg.SvgDecoder
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.practicum.android.diploma.common.di.appModule
import ru.practicum.android.diploma.common.di.detailModule
import ru.practicum.android.diploma.common.di.favouritesModule
import ru.practicum.android.diploma.common.di.searchModule

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        configureImageLoader()

        startKoin {
            androidContext(this@App)
            modules(
                appModule,
                searchModule,
                detailModule,
                favouritesModule,
            )
        }
    }

    private fun configureImageLoader() {
        val imageClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request()
                    .newBuilder()
                    .header("User-Agent", IMAGE_USER_AGENT)
                    .build()

                chain.proceed(request)
            }
            .build()

        SingletonImageLoader.setSafe { context ->
            ImageLoader.Builder(context)
                .components {
                    add(
                        OkHttpNetworkFetcherFactory(
                            callFactory = { imageClient },
                        )
                    )
                    add(SvgDecoder.Factory())
                }
                .build()
        }
    }

    companion object {
        const val SHARED_PREF_KEY = "diploma-shared-pref-key"

        private const val IMAGE_USER_AGENT =
            "PracticumAndroidDiploma/1.0 " +
                "(https://github.com/frrenzy/practicum-android-diploma)"
    }
}
