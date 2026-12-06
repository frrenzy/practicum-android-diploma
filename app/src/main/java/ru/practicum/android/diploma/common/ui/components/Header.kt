package ru.practicum.android.diploma.common.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.theme.Dimens

@Composable
fun Header(
    @StringRes titleId: Int,
    onBackClick: (() -> Unit)? = null,
    content: @Composable (() -> Unit)? = null,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = Dimens.PaddingMedium,
                horizontal = Dimens.PaddingSmall
            )
            .height(Dimens.HeaderHeight)
    ) {
        val titleModifier = if (onBackClick == null) {
            Modifier
                .weight(1f)
                .padding(start = Dimens.ScreenPadding)
        } else {
            Modifier.weight(1f)
        }

        if (onBackClick != null) {
            IconButton(icon = IconName.ArrowBack, tint = MaterialTheme.colorScheme.onSurface) {
                onBackClick()
            }
        }

        Text(
            text = stringResource(titleId),
            style = MaterialTheme.typography.titleLarge,
            modifier = titleModifier,
        )

        content?.invoke()
    }
}

@Preview
@Composable
private fun HeaderPreview() {
    Column {
        Header(R.string.job)
        Header(R.string.job, onBackClick = {})
        Header(R.string.job) {
            LocalIcon(IconName.Share)
        }
        Header(R.string.job, onBackClick = {}) {
            LocalIcon(IconName.Share)
        }
    }
}
