package ru.practicum.android.diploma.details.ui.components

import android.util.Log
import androidx.compose.foundation.background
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.Address
import ru.practicum.android.diploma.common.domain.models.FilterArea
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.common.util.imageRequest
import ru.practicum.android.diploma.common.domain.models.Employer as EmployerModel

@Composable
private fun Location(address: Address?, areaName: String) {
    val text = address?.raw ?: areaName
    Text(text = text, style = MaterialTheme.typography.bodyLarge)
}

@Composable
fun Employer(employer: EmployerModel, address: Address?, area: FilterArea) {
    val context = LocalContext.current

    Row(
        horizontalArrangement = Arrangement.spacedBy(Dimens.PaddingMedium),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(Dimens.CornerRadius))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(Dimens.PaddingLarge)
    ) {
        AsyncImage(
            model = imageRequest(employer.logo, context),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            placeholder = painterResource(R.drawable.ic_placeholder_32),
            onError = { state ->
                Log.d("EMPLOYER", "Employer: ${state.result.throwable}")
            },
            modifier = Modifier
                .size(48.dp)
        )

        Column {
            Text(text = employer.name, style = MaterialTheme.typography.titleLarge)
            Location(address = address, areaName = area.name)
        }
    }
}

@Preview
@Composable
private fun EmployerPreviewWithAddress() {
    Employer(
        employer = EmployerModel(
            id = "1",
            name = "Eдa",
            logo = "https://upload.wikimedia.org/wikipedia/commons/6/6f/Logo_of_Twitter.svg"
        ),
        address = Address(
            id = "1",
            city = "Санкт-Петербург",
            street = "Невский проспект",
            building = "2",
            raw = "Санкт-Петербург, Невский проспект, 2",
        ),
        area = FilterArea(
            id = 2,
            name = "Санкт-Петербург",
            parentId = 113,
            areas = emptyList(),
        )
    )
}

@Preview
@Composable
private fun EmployerPreviewWithoutAddress() {
    Employer(
        employer = EmployerModel(
            id = "1",
            name = "Eдa",
            logo = "https://upload.wikimedia.org/wikipedia/commons/6/6f/Logo_of_Twitter.svg"
        ),
        address = null,
        area = FilterArea(
            id = 2,
            name = "Санкт-Петербург",
            parentId = 113,
            areas = emptyList(),
        )
    )
}
