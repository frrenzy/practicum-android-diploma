package ru.practicum.android.diploma.favourites.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.practicum.android.diploma.favourites.data.db.entities.JobEntity

@Dao
interface FavouriteJobsDao {
    @Query("SELECT * FROM favourite_jobs")
    fun getJobs(): List<JobEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addJob(job: JobEntity): Long

    @Delete
    suspend fun removeJob(job: JobEntity): Int
}
