package ru.practicum.android.diploma.common.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import coil3.compose.AsyncImage
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.domain.models.Salary
import ru.practicum.android.diploma.common.ui.theme.Dimens
import java.text.NumberFormat
import java.util.Locale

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

            Text(
                text = formatSalary(job.salary),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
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

    var isImageLoaded by remember(logo) {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier
            .size(Dimens.JobLogoSize)
            .clip(shape)
            .border(
                width = Dimens.JobLogoBorderWidth,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = shape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (!isImageLoaded || logo.isNullOrBlank()) {
            JobLogoPlaceholder()
        }

        if (!logo.isNullOrBlank()) {
            AsyncImage(
                model = logo,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(Dimens.JobLogoSize)
                    .alpha(if (isImageLoaded) 1f else 0f),
                onLoading = {
                    isImageLoaded = false
                },
                onSuccess = {
                    isImageLoaded = true
                },
                onError = {
                    isImageLoaded = false
                },
            )
        }
    }
}

@Composable
private fun JobLogoPlaceholder() {
    LocalIcon(
        icon = IconName.Placeholder,
        tint = MaterialTheme.colorScheme.outline,
        size = Dimens.JobLogoPlaceholderSize,
    )
}

@Composable
private fun formatSalary(salary: Salary?): String {
    val from = salary?.from
    val to = salary?.to

    if (from == null && to == null) {
        return stringResource(R.string.salary_not_specified)
    }

    val amount = when {
        from != null && to != null && from == to -> {
            formatAmount(from)
        }

        from != null && to != null -> {
            stringResource(
                R.string.salary_range,
                formatAmount(from),
                formatAmount(to),
            )
        }

        from != null -> {
            stringResource(
                R.string.salary_from,
                formatAmount(from),
            )
        }

        to != null -> {
            stringResource(
                R.string.salary_to,
                formatAmount(to),
            )
        }

        else -> ""
    }

    val currency = when (salary?.currency) {
        "RUR", "RUB" -> "₽"
        "BYR" -> "Br"
        "USD" -> "$"
        "EUR" -> "€"
        "KZT" -> "₸"
        "UAH" -> "₴"
        "AZN" -> "₼"
        "UZS" -> "сум"
        "GEL" -> "₾"
        "KGT" -> "сом"
        "GBP" -> "£"
        "CNY" -> "¥"
        else -> salary?.currency.orEmpty()
    }

    return listOf(amount, currency)
        .filter { it.isNotBlank() }
        .joinToString(" ")
}

private fun formatAmount(amount: Int): String {
    return NumberFormat
        .getIntegerInstance(Locale.forLanguageTag("ru-RU"))
        .format(amount)
}
