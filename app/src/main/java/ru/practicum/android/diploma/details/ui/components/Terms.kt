package ru.practicum.android.diploma.details.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.Employment
import ru.practicum.android.diploma.common.domain.models.Experience
import ru.practicum.android.diploma.common.domain.models.Schedule
import ru.practicum.android.diploma.common.ui.theme.Dimens

@Composable
private fun Experience(experience: Experience?) {
    experience?.let {
        Column(
            verticalArrangement = Arrangement.spacedBy(Dimens.PaddingSmall),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(R.string.job_experience), style = MaterialTheme.typography.titleMedium)
            Text(text = it.name, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun WorkSchedule(schedule: Schedule?, employment: Employment?) {
    val text = listOfNotNull(employment?.name, schedule?.name).joinToString()

    Text(text = text, style = MaterialTheme.typography.bodyLarge)
}

@Composable
fun Terms(experience: Experience?, schedule: Schedule?, employment: Employment?) {
    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.PaddingMedium),
        modifier = Modifier.fillMaxWidth()
    ) {
        Experience(experience = experience)
        WorkSchedule(schedule = schedule, employment = employment)
    }
}

@Preview
@Composable
private fun TermsPreviewFull() {
    Terms(
        experience = Experience(
            id = "1",
            name = "1-3 goda",
        ),
        employment = Employment(
            id = "1",
            name = "Full week",
        ),
        schedule = Schedule(
            id = "1",
            name = "Remote"
        )
    )
}

@Preview
@Composable
private fun TermsPreviewWithoutExperience() {
    Terms(
        experience = null,
        employment = Employment(
            id = "1",
            name = "Full week",
        ),
        schedule = Schedule(
            id = "1",
            name = "Remote"
        )
    )
}

@Preview
@Composable
private fun TermsPreviewWithoutEmployment() {
    Terms(
        experience = Experience(
            id = "1",
            name = "1-3 goda",
        ),
        employment = null,
        schedule = Schedule(
            id = "1",
            name = "Remote"
        )
    )
}

@Preview
@Composable
private fun TermsPreviewWithoutSchedule() {
    Terms(
        experience = Experience(
            id = "1",
            name = "1-3 goda",
        ),
        employment = Employment(
            id = "1",
            name = "Full week",
        ),
        schedule = null,
    )
}
