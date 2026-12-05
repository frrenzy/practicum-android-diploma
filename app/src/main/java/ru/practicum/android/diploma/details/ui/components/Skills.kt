package ru.practicum.android.diploma.details.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.theme.Dimens

@Composable
private fun Skill(skill: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            stringResource(R.string.marker),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = Dimens.PaddingMedium),
        )
        Text(text = skill, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun Skills(skills: List<String>) {
    if (skills.isEmpty()) return

    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.PaddingLarge),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = stringResource(R.string.job_skills), style = MaterialTheme.typography.titleLarge)

        Column(modifier = Modifier.fillMaxWidth()) {
            skills.forEach {
                Skill(skill = it)
            }
        }
    }
}


@Preview
@Composable
private fun SkillsPreview() {
    Skills(
        skills = listOf(
            "Kotlin oeut hoenut haoenuth onethu naoteu noethu notehu notheu ntoheun thoenu theonut he",
            "Android SDK",
            "Jetpack Compose",
            "Coroutines",
            "Unit-тесты"
        )
    )
}
