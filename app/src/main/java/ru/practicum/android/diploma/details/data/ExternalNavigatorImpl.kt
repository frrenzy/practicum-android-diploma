package ru.practicum.android.diploma.details.data

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.details.domain.ExternalNavigator

class ExternalNavigatorImpl(private val context: Context) : ExternalNavigator {
    override fun openEmail(addresses: Array<String>) {
        val shareIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, addresses)

            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }

        val chooserIntent =
            Intent.createChooser(shareIntent, context.getString(R.string.share_email)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }

        context.startActivity(chooserIntent)
    }

    override fun openPhone(phone: String) {
        val shareIntent = Intent(Intent.ACTION_DIAL).apply {
            data = ("tel:$phone").toUri()
        }

        val chooserIntent =
            Intent.createChooser(shareIntent, context.getString(R.string.share_phone)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }

        context.startActivity(chooserIntent)
    }

    override fun shareJob(url: String) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, url)

            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }

        val chooserIntent =
            Intent.createChooser(shareIntent, context.getString(R.string.share_job)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }

        context.startActivity(chooserIntent)
    }
}
