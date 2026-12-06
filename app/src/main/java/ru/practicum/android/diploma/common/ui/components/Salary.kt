package ru.practicum.android.diploma.common.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.Salary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun Salary(salary: Salary?) {
    Text(
        text = formatSalary(salary),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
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
