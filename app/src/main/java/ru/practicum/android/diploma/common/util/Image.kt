package ru.practicum.android.diploma.common.util

import android.content.Context
import coil3.network.NetworkHeaders
import coil3.network.httpHeaders
import coil3.request.ImageRequest

fun imageRequest(url: String, context: Context): ImageRequest {
    val headers = NetworkHeaders.Builder()
        .set("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36")
        .build()

    return ImageRequest.Builder(context).data(url).httpHeaders(headers).build()
}
