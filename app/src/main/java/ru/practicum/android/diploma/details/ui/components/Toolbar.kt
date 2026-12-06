package ru.practicum.android.diploma.details.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.components.IconName
import ru.practicum.android.diploma.common.ui.components.LocalIcon
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.details.presentation.DetailViewModel

@Composable
private fun IconButton(icon: IconName, tint: Color, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier
            .size(Dimens.ButtonIconSize)
    ) {
        LocalIcon(icon = icon, tint = tint)
    }
}

@Composable
fun Toolbar(url: String, onBackClick: () -> Unit) {
    val viewModel = koinViewModel<DetailViewModel>()

    val isLiked by viewModel.isLiked.collectAsState()
    val (likeIcon, tint) = when (isLiked) {
        true -> Pair(IconName.HeartFilled, MaterialTheme.colorScheme.error)
        false -> Pair(IconName.HeartEmpty, MaterialTheme.colorScheme.onSurface)
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = Dimens.PaddingMedium,
                horizontal = Dimens.PaddingSmall
            )
    ) {
        IconButton(icon = IconName.ArrowBack, tint = MaterialTheme.colorScheme.onSurface) {
            onBackClick()
        }

        Text(
            text = stringResource(R.string.job),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.weight(1f)
        )

        IconButton(icon = IconName.Share, tint = MaterialTheme.colorScheme.onSurface) {
            viewModel.shareJob(url)
        }

        IconButton(icon = likeIcon, tint = tint) {
            viewModel.onLike()
        }
    }
}

@Preview
@Composable
private fun ToolbarPreview() {
    Toolbar("aboba") { }
}
