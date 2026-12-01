package ru.practicum.android.diploma.common.util

sealed interface NetworkResource<out T> {

    data class Success<T>(
        val data: T,
    ) : NetworkResource<T>

    data class Error(
        val error: Throwable,
    ) : NetworkResource<Nothing>
}
