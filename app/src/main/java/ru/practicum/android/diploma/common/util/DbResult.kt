package ru.practicum.android.diploma.common.util

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

sealed interface DbResult<out T> {
    data class Success<T>(
        val data: T,
    ) : DbResult<T>

    object Error : DbResult<Nothing>
}

fun <T> Flow<T>.asDbResult(): Flow<DbResult<T>> = this
    .map<T, DbResult<T>> { DbResult.Success(it) }
    .catch { emit(DbResult.Error) }
