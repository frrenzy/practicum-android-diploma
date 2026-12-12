package ru.practicum.android.diploma.details.domain

interface ExternalNavigator {
    fun shareJob(url: String)
    fun openEmail(addresses: Array<String>)
    fun openPhone(phone: String)
}
