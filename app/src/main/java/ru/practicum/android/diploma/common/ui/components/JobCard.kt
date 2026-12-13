package ru.practicum.android.diploma.common.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.ui.theme.Dimens

@Composable
fun JobCard(
    job: JobCard,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick(job.id) }
            .padding(vertical = Dimens.PaddingMedium),
        horizontalArrangement = Arrangement.spacedBy(
            Dimens.JobCardSpacing
        ),
        verticalAlignment = Alignment.Top,
    ) {
        JobLogo(logo = job.logo)

        Column(
            modifier = Modifier.weight(1f),
        ) {
            Text(
                text = listOfNotNull(
                    job.name,
                    job.city?.takeIf { it.isNotBlank() }
                ).joinToString(", "),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )

            job.company?.takeIf { it.isNotBlank() }?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            Salary(salary = job.salary)
        }
    }
}

@Composable
private fun JobLogo(
    logo: String?,
) {
    val shape = RoundedCornerShape(
        Dimens.JobLogoCornerRadius
    )

    val placeholder = painterResource(
        R.drawable.ic_placeholder_32
    )

    AsyncImage(
        model = logo?.takeIf { it.isNotBlank() },
        contentDescription = null,
        placeholder = placeholder,
        error = placeholder,
        fallback = placeholder,
        contentScale = ContentScale.Fit,
        modifier = Modifier
            .size(Dimens.JobLogoSize)
            .clip(shape)
            .border(
                width = Dimens.JobLogoBorderWidth,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = shape,
            ),
    )
}
