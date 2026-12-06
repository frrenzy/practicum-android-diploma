package ru.practicum.android.diploma.common.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import ru.practicum.android.diploma.common.ui.theme.Dimens

@Composable
fun IconButton(icon: IconName, tint: Color, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier
            .size(Dimens.ButtonIconSize)
    ) {
        LocalIcon(icon = icon, tint = tint)
    }
}
