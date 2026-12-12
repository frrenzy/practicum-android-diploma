package ru.practicum.android.diploma.details.ui

import android.text.Spanned
import android.text.style.BulletSpan
import android.text.style.RelativeSizeSpan

private const val H3 = 1.3f
private const val H2 = 1.4f

enum class DescriptionLineType {
    TEXT,
    BULLET,
    HEADING_MEDIUM,
    HEADING_LARGE
}

data class DescriptionLine(
    val text: String,
    val type: DescriptionLineType
)

fun Spanned.getDescriptionLines(): List<DescriptionLine> {
    var offset = 0

    return toString()
        .trimEnd()
        .split('\n')
        .mapNotNull { line ->
            val start = offset
            val end = start + line.length
            offset = end + 1

            if (line.isBlank()) {
                null
            } else {
                DescriptionLine(
                    text = line.trim(),
                    type = getLineType(start, end)
                )
            }
        }
}

private fun Spanned.getLineType(
    start: Int,
    end: Int
): DescriptionLineType {
    val isBullet = getSpans(
        start,
        end,
        BulletSpan::class.java
    ).isNotEmpty()

    val headingSize = getSpans(
        start,
        end,
        RelativeSizeSpan::class.java
    ).firstOrNull()?.sizeChange

    return when {
        isBullet -> DescriptionLineType.BULLET
        headingSize == H3 -> DescriptionLineType.HEADING_MEDIUM
        headingSize == H2 -> DescriptionLineType.HEADING_LARGE
        else -> DescriptionLineType.TEXT
    }
}
