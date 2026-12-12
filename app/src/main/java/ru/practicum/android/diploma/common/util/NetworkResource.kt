package ru.practicum.android.diploma.common.util

sealed interface NetworkResource<out T> {

    data class Success<T>(
        val data: T,
    ) : NetworkResource<T>

    object NetworkError : NetworkResource<Nothing>
    data class Error(
        val errorMessage: String,
    ) : NetworkResource<Nothing>
}
