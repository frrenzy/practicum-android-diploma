package ru.practicum.android.diploma.search.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.components.IconName
import ru.practicum.android.diploma.common.ui.components.LocalIcon
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.search.domain.models.SearchFilters

@Composable
fun Filters(
    filters: SearchFilters,
    onSalaryChanged: (String) -> Unit,
    onClearSalary: () -> Unit,
    onOnlyWithSalaryChanged: (Boolean) -> Unit,
    onApplyClick: () -> Unit,
    onResetClick: () -> Unit,
    onBackClick: () -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        FilterHeader(
            onBackClick = onBackClick,
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = Dimens.ScreenPadding),
        ) {
            Spacer(
                modifier = Modifier.height(Dimens.PaddingLarge),
            )

            SalaryInput(
                value = filters.salary?.toString().orEmpty(),
                onValueChanged = onSalaryChanged,
                onClearClick = onClearSalary,
            )

            Spacer(
                modifier = Modifier.height(Dimens.FilterFieldsSpacing),
            )

            SalaryCheckbox(
                checked = filters.onlyWithSalary,
                onCheckedChange = onOnlyWithSalaryChanged,
            )

            Spacer(
                modifier = Modifier.weight(1f),
            )

            if (filters.hasFilters) {
                FilterActions(
                    onApplyClick = {
                        keyboardController?.hide()
                        focusManager.clearFocus()
                        onApplyClick()
                    },
                    onResetClick = {
                        keyboardController?.hide()
                        focusManager.clearFocus()
                        onResetClick()
                    },
                )
            }

            Spacer(
                modifier = Modifier.height(Dimens.FilterBottomPadding),
            )
        }
    }
}

@Composable
private fun FilterHeader(
    onBackClick: () -> Unit,
) {
    val backDescription = stringResource(R.string.filter_back)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.SearchHeaderHeight)
            .padding(horizontal = Dimens.PaddingSmall),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .size(Dimens.ButtonIconSize)
                .semantics {
                    contentDescription = backDescription
                },
        ) {
            LocalIcon(
                icon = IconName.ArrowBack,
            )
        }

        Text(
            text = stringResource(R.string.filter_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }
}

@Composable
private fun SalaryInput(
    value: String,
    onValueChanged: (String) -> Unit,
    onClearClick: () -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val clearDescription = stringResource(R.string.filter_clear_salary)

    BasicTextField(
        value = value,
        onValueChange = onValueChanged,
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.FilterSalaryFieldHeight)
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(Dimens.CornerRadius),
            ),
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            color = MaterialTheme.colorScheme.onSurface,
        ),
        cursorBrush = SolidColor(
            MaterialTheme.colorScheme.primary,
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done,
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                keyboardController?.hide()
                focusManager.clearFocus()
            },
        ),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = Dimens.PaddingLarge,
                        end = Dimens.PaddingSmall,
                    ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = stringResource(R.string.filter_salary_label),
                        style = MaterialTheme.typography.bodySmall,
                        color = if (value.isEmpty()) {
                            MaterialTheme.colorScheme.outline
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        },
                    )

                    Box {
                        if (value.isEmpty()) {
                            Text(
                                text = stringResource(R.string.filter_salary_hint),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.outline,
                            )
                        }

                        innerTextField()
                    }
                }

                if (value.isNotEmpty()) {
                    IconButton(
                        onClick = onClearClick,
                        modifier = Modifier.semantics {
                            contentDescription = clearDescription
                        },
                    ) {
                        LocalIcon(
                            icon = IconName.Cross,
                        )
                    }
                }
            }
        },
    )
}

@Composable
private fun SalaryCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.FilterCheckboxRowHeight)
            .toggleable(
                value = checked,
                role = Role.Checkbox,
                onValueChange = onCheckedChange,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.filter_only_with_salary),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f),
        )

        LocalIcon(
            icon = if (checked) {
                IconName.BoxFilled
            } else {
                IconName.BoxEmpty
            },
            tint = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun FilterActions(
    onApplyClick: () -> Unit,
    onResetClick: () -> Unit,
) {
    Button(
        onClick = onApplyClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.FilterButtonHeight),
        shape = RoundedCornerShape(Dimens.CornerRadius),
    ) {
        Text(
            text = stringResource(R.string.filter_apply),
            style = MaterialTheme.typography.titleMedium,
        )
    }

    Spacer(
        modifier = Modifier.height(Dimens.PaddingMedium),
    )

    TextButton(
        onClick = onResetClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text = stringResource(R.string.filter_reset),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.error,
        )
    }
}
