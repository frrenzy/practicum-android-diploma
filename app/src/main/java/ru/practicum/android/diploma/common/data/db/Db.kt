package ru.practicum.android.diploma.common.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ru.practicum.android.diploma.favourites.data.db.dao.FavouriteJobsDao
import ru.practicum.android.diploma.favourites.data.db.entities.JobEntity


@Database(
    version = 1,
    entities = [JobEntity::class]
)
@TypeConverters(DbTypeConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favouriteJobsDao(): FavouriteJobsDao
}
