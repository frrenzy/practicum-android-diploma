package ru.practicum.android.diploma.details.ui.components

import android.text.Html
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import ru.practicum.android.diploma.details.ui.toAnnotatedString

@Composable
fun Description(description: String) {
    val text = remember(description) {
        Html
            .fromHtml(
                description,
                Html.FROM_HTML_MODE_COMPACT and Html.FROM_HTML_SEPARATOR_LINE_BREAK_PARAGRAPH
            )
            .toAnnotatedString()
    }

    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge
    )
}
