package ru.practicum.android.diploma.common.di

import android.content.Context
import androidx.room.Room
import com.google.gson.Gson
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.practicum.android.diploma.App
import ru.practicum.android.diploma.common.data.db.AppDatabase
import ru.practicum.android.diploma.common.data.db.DbTypeConverter
import ru.practicum.android.diploma.common.util.InternetConnectionService

val appModule = module {
    single {
        androidContext()
            .getSharedPreferences(App.SHARED_PREF_KEY, Context.MODE_PRIVATE)
    }

    single {
        Gson()
    }

    single {
        InternetConnectionService(androidContext())
    }

    single {
        DbTypeConverter(get())
    }

    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "database.db"
        )
            .fallbackToDestructiveMigration(true)
            .addTypeConverter(get<DbTypeConverter>())
            .build()
    }
}
