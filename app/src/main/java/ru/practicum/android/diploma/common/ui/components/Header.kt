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
    val hasBackIcon = onBackClick != null
    val startPadding = if (hasBackIcon) {
        Dimens.PaddingSmall
    } else {
        Dimens.ScreenPadding
    }

    val hasContent = content != null
    val endPadding = if (hasContent) {
        Dimens.PaddingSmall
    } else {
        Dimens.ScreenPadding
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = Dimens.PaddingMedium)
            .padding(start = startPadding, end = endPadding)
            .height(Dimens.HeaderHeight)
    ) {
        if (onBackClick != null) {
            IconButton(icon = IconName.ArrowBack, tint = MaterialTheme.colorScheme.onSurface) {
                onBackClick()
            }
        }

        Text(
            text = stringResource(titleId),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.weight(1f),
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
