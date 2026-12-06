package ru.practicum.android.diploma.search.domain.models

sealed class SearchException(message: String) : Exception(message) {

    class NoInternet : SearchException("No internet connection")

    class ServerError : SearchException("Search request failed")
}
