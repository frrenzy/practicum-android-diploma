package ru.practicum.android.diploma.common.di

import android.content.Context
import androidx.room.Room
import com.google.gson.Gson
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.practicum.android.diploma.App

val appModule = module {
    single {
        androidContext()
            .getSharedPreferences(App.SHARED_PREF_KEY, Context.MODE_PRIVATE)
    }

    single {
        Gson()
    }
}
