package ru.practicum.android.diploma.details.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.practicum.android.diploma.common.domain.models.Salary
import ru.practicum.android.diploma.common.ui.components.Salary
import ru.practicum.android.diploma.common.ui.theme.Dimens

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
