package ru.practicum.android.diploma.details.ui

import android.text.Spanned
import android.text.style.BulletSpan
import android.text.style.RelativeSizeSpan
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.unit.sp
import ru.practicum.android.diploma.common.ui.theme.BodyLarge
import ru.practicum.android.diploma.common.ui.theme.TitleLarge
import ru.practicum.android.diploma.common.ui.theme.TitleMedium

private const val H3 = 1.3f
private const val H2 = 1.4f

// offsets и bulletRanges делал с нейронкой, осознаю только на 80%
fun Spanned.toAnnotatedString(): AnnotatedString = buildAnnotatedString {
    val spanned = this@toAnnotatedString
    val bulletSpans = spanned.getSpans(0, spanned.length, BulletSpan::class.java)
    val bulletStarts = bulletSpans.map { spanned.getSpanStart(it) }.toSet()
    val inBullet = { idx: Int ->
        bulletSpans.any { idx in spanned.getSpanStart(it)..spanned.getSpanEnd(it) }
    }
    val bulletPrefix = "\u2022\t"

    // 1. Build text in one pass while tracking mapped indices
    val offsets = IntArray(spanned.length + 1)
    for ((i, c) in spanned.withIndex()) {
        val skipNewline =
            c == '\n' && (length == 0 || toAnnotatedString().last() == '\n' && (inBullet(i) || i + 1 in bulletStarts))
        if (!skipNewline) {
            if (i in bulletStarts) append(bulletPrefix)
            offsets[i] = length
            append(c)
        } else {
            offsets[i] = length
        }
    }
    offsets[spanned.length] = length

    // Trim trailing newlines by slicing at the end if needed
    val trimmedLength = toAnnotatedString().trimEnd('\n').length
    for (i in offsets.indices) offsets[i] = offsets[i].coerceAtMost(trimmedLength)

    addStyle(BodyLarge.toSpanStyle(), 0, trimmedLength)

    // 2. Apply all spans
    val bulletRanges = mutableListOf<IntRange>()
    spanned.getSpans(0, spanned.length, Any::class.java).forEach { span ->
        val rawStart = spanned.getSpanStart(span)
        val rawEnd = spanned.getSpanEnd(span)
        val start = offsets[rawStart]
        val end = offsets[rawEnd]
        if (start >= end) return@forEach

        when (span) {
            is RelativeSizeSpan -> when (span.sizeChange) {
                H3 -> addStyle(TitleMedium.toSpanStyle(), start, end)
                H2 -> addStyle(TitleLarge.toSpanStyle(), start, end)
            }

            is BulletSpan -> {
                val bulletStart = (start - bulletPrefix.length).coerceAtLeast(0)
                bulletRanges += bulletStart..end
            }
        }
    }

    // 3. Merge adjacent bullet blocks into single ParagraphStyles
    val text = toAnnotatedString().text
    bulletRanges.sortedBy { it.first }
        .fold(mutableListOf<IntRange>()) { acc, range ->
            val last = acc.lastOrNull()
            if (last != null && range.first <= last.last + 1) {
                acc[acc.lastIndex] =
                    last.first..maxOf(last.last, range.last)
            } else {
                acc += range
            }
            acc
        }
        .forEach { range ->
            val end = if (range.last > range.first && text[range.last - 1] == '\n') {
                range.last - 1
            } else {
                range.last
            }
            if (range.first < end) {
                addStyle(ParagraphStyle(textIndent = TextIndent(firstLine = 8.sp, restLine = 20.sp)), range.first, end)
            }
        }
}
