package ru.practicum.android.diploma.collaborators.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.theme.Dimens

@Composable
fun Collaborators() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Dimens.ScreenPadding)
    ) {
        Text(
            text = stringResource(R.string.collaborators),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(vertical = Dimens.PaddingLarge)
        )

        Column(verticalArrangement = Arrangement.spacedBy(Dimens.PaddingMedium)) {
            Text(
                text = stringResource(R.string.collaborators_title),
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = Dimens.PaddingLarge)
            )
            Text(text = "Иван Сизов - лид", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Татьяна Вихрянова - разработчик", style = MaterialTheme.typography.bodyLarge)
        }
    }
}
