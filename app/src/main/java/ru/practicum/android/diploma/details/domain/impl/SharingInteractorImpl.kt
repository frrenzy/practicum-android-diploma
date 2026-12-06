package ru.practicum.android.diploma.details.domain.impl

import ru.practicum.android.diploma.details.domain.ExternalNavigator
import ru.practicum.android.diploma.details.domain.SharingInteractor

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
