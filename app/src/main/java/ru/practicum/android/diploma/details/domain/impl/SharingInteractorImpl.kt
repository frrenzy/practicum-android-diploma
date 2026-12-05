package ru.practicum.android.diploma.details.domain.impl

import com.example.playlistmaker.sharing.domain.SharingInteractor
import ru.practicum.android.diploma.details.domain.ExternalNavigator

class SharingInteractorImpl(
    private val externalNavigator: ExternalNavigator,
) : SharingInteractor {
    override fun openEmail(addresses: Array<String>) {
        externalNavigator.openEmail(addresses)
    }

    override fun openPhone(phone: String) {
        externalNavigator.openPhone(phone)
    }

    override fun shareJob(url: String) {
        externalNavigator.shareJob(url)
    }
}
