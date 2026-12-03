package ru.practicum.android.diploma.common.util

sealed interface DbResult<out T> {

    data class Success<T>(
        val data: T,
    ) : DbResult<T>

    data object Conflict : DbResult<Nothing>
}
