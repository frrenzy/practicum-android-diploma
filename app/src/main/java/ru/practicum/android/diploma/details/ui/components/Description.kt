package ru.practicum.android.diploma.details.ui.components

import android.text.Html
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.details.ui.DescriptionLineType
import ru.practicum.android.diploma.details.ui.getDescriptionLines

@Composable
fun Description(description: String) {
    val lines = remember(description) {
        Html.fromHtml(
            description,
            Html.FROM_HTML_MODE_COMPACT
        ).getDescriptionLines()
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        lines.forEachIndexed { index, line ->
            when (line.type) {
                DescriptionLineType.HEADING_LARGE -> {
                    if (index > 0) {
                        Spacer(
                            modifier = Modifier.height(Dimens.PaddingLarge)
                        )
                    }

                    Text(
                        text = line.text,
                        style = MaterialTheme.typography.titleLarge
                    )

                    if (index == 0) {
                        Spacer(
                            modifier = Modifier.height(Dimens.PaddingLarge)
                        )
                    }
                }

                DescriptionLineType.HEADING_MEDIUM -> {
                    if (index > 0) {
                        Spacer(
                            modifier = Modifier.height(Dimens.PaddingLarge)
                        )
                    }

                    Text(
                        text = line.text,
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                DescriptionLineType.BULLET -> {
                    BulletItem(text = line.text)
                }

                DescriptionLineType.TEXT -> {
                    Text(
                        text = line.text,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun BulletItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = Dimens.PaddingMedium),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "\u2022",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(
            modifier = Modifier.width(Dimens.PaddingSmall)
        )

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
    }
}
