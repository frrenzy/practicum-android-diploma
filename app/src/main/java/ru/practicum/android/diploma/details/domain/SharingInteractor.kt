package com.example.playlistmaker.sharing.domain

interface SharingInteractor {
    fun shareJob(url: String)
    fun openEmail(addresses: Array<String>)
    fun openPhone(phone: String)
}
