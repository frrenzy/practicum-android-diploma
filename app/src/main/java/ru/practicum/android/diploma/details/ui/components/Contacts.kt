package ru.practicum.android.diploma.details.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.Contacts
import ru.practicum.android.diploma.common.domain.models.Phone
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.details.presentation.DetailViewModel

@Composable
private fun Phone(phone: Phone) {
    val viewModel = koinViewModel<DetailViewModel>()

    if (phone.comment.isNullOrEmpty()) {
        Row {
            Text(text = "Телефон" + ": ", style = MaterialTheme.typography.titleMedium)
            Text(
                text = phone.formatted,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.clickable(enabled = true) {
                    viewModel.openPhone(phone.formatted)
                }
            )
        }
    } else {
        Row {
            Text(text = "Телефон" + ": ", style = MaterialTheme.typography.titleMedium)
            Column {
                Text(
                    text = phone.formatted,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.clickable(enabled = true) {
                        viewModel.openPhone(phone.formatted)
                    }
                )
                Text(text = phone.comment, style = MaterialTheme.typography.bodySmall)
            }

        }
    }
}

@Composable
fun Contacts(contacts: Contacts?) {
    if (contacts == null) return

    val viewModel = koinViewModel<DetailViewModel>()

    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.PaddingMedium),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = stringResource(R.string.job_contacts), style = MaterialTheme.typography.titleLarge)

        Text(text = contacts.name)

        Column(
            verticalArrangement = Arrangement.spacedBy(Dimens.PaddingSmall),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (contacts.email.isNotEmpty()) {
                Row {
                    Text(text = stringResource(R.string.job_email) + ": ", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = contacts.email,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.clickable(enabled = true) {
                            viewModel.openEmail(contacts.email)
                        }
                    )
                }
            }

            contacts.phones.forEach {
                Phone(it)
            }
        }
    }
}

@Preview
@Composable
private fun ContactsPreview() {
    Contacts(
        contacts = Contacts(
            id = "5",
            name = "Попов Андрей Сергеевич",
            email = "123@gmail.com",
            phones = listOf(
                Phone(
                    comment = "rabo4ij",
                    formatted = "+7 (999) 678-90-12"
                ),
                Phone(
                    comment = null,
                    formatted = "+7 (999) 432-10-98"
                )
            )
        )
    )
}
