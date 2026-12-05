package ru.practicum.android.diploma.details.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.Salary
import ru.practicum.android.diploma.common.ui.theme.Dimens
import java.util.Currency


@Composable
fun Salary(salary: Salary?) {
    val locale = LocalLocale.current
    val text = salary?.let {
        val currencySymbol = it.currency?.let { currency ->
            Currency.getInstance(currency).getSymbol(locale.platformLocale)
        }

        val fromPart = it.from?.let { from -> stringResource(R.string.salary_from, from, from) }
        val toPart = it.to?.let { to -> stringResource(R.string.salary_to, to, to) }

        listOfNotNull(fromPart, toPart, currencySymbol).joinToString(" ")
    } ?: return

    Text(text = text, style = MaterialTheme.typography.titleLarge)
}

@Composable
fun Title(name: String, salary: Salary?) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Dimens.PaddingSmall)
    ) {
        Text(text = name, style = MaterialTheme.typography.headlineLarge)
        Salary(salary = salary)
    }
}

@Preview
@Composable
private fun TitlePreview() {
    Title(
        name = "Работа",
        salary = Salary(
            currency = "USD",
            from = null,
            to = 100,
        )
    )
}
