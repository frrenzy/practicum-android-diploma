package ru.practicum.android.diploma.common.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.theme.Dimens

enum class IconName(@param:DrawableRes val resId: Int) {
    ArrowBack(R.drawable.ic_arrow_back_24),
    ArrowForward(R.drawable.ic_arrow_forward_24),
    BoxEmpty(R.drawable.ic_box_empty_24),
    BoxFilled(R.drawable.ic_box_filled_24),
    CircleEmpty(R.drawable.ic_circle_empty_24),
    CircleFilled(R.drawable.ic_circle_filled_24),
    Cross(R.drawable.ic_cross_24),
    FilterEmpty(R.drawable.ic_filter_empty_24),
    FilterFilled(R.drawable.ic_filter_filled_24),
    HeartEmpty(R.drawable.ic_heart_empty_24),
    HeartFilled(R.drawable.ic_heart_filled_24),
    Home(R.drawable.ic_home_24),
    Loader(R.drawable.ic_loader_48),
    Placeholder(R.drawable.ic_placeholder_32),
    Search(R.drawable.ic_search_24),
    Share(R.drawable.ic_share_24),
    Team(R.drawable.ic_team_24),
}

@Composable
fun LocalIcon(
    icon: IconName,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onSurface,
    size: Dp = Dimens.IconSize,
) {
    Box(modifier = modifier) {
        Icon(
            painter = painterResource(icon.resId),
            tint = tint,
            contentDescription = null,
            modifier = Modifier.size(size)
        )
    }
}

@Preview
@Composable
private fun IconPreview() {
    val tint = MaterialTheme.colorScheme.primary

    LazyColumn {
        items(IconName.entries.toTypedArray()) { icon ->
            val size = when (icon) {
                IconName.Loader -> 48.dp
                IconName.Placeholder -> 32.dp
                else -> Dimens.IconSize
            }

            LocalIcon(icon = icon, size = size, tint = tint, modifier = Modifier.border(1.dp, Color.Red))
        }
    }
}
