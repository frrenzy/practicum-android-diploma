package ru.practicum.android.diploma.details.domain

interface SharingInteractor {
    fun shareJob(url: String)
    fun openEmail(addresses: Array<String>)
    fun openPhone(phone: String)
}
