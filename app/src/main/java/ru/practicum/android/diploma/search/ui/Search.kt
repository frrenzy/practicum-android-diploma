package ru.practicum.android.diploma.search.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.components.IconName
import ru.practicum.android.diploma.common.ui.components.JobCard
import ru.practicum.android.diploma.common.ui.components.LocalIcon
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.search.presentation.SearchState

@Composable
fun Search(
    query: String,
    state: SearchState,
    hasFilters: Boolean,
    onQueryChanged: (String) -> Unit,
    onClearClick: () -> Unit,
    onFilterClick: () -> Unit,
    onJobClick: (String) -> Unit,
    onLoadNextPage: () -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    LaunchedEffect(state) {
        if (state == SearchState.Loading) {
            keyboardController?.hide()
            focusManager.clearFocus()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = Dimens.ScreenPadding),
    ) {
        SearchHeader(
            hasFilters = hasFilters,
            onFilterClick = onFilterClick,
        )

        SearchInput(
            query = query,
            onQueryChanged = onQueryChanged,
            onClearClick = onClearClick,
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center,
        ) {
            when (state) {
                SearchState.Initial -> {
                    SearchInitial()
                }

                SearchState.Waiting -> Unit

                SearchState.Loading -> {
                    SearchLoading()
                }

                is SearchState.Content -> {
                    SearchResults(
                        state = state,
                        onJobClick = onJobClick,
                        onLoadNextPage = onLoadNextPage,
                    )
                }

                SearchState.Empty -> {
                    SearchEmpty()
                }

                SearchState.NoInternet -> {
                    SearchPlaceholder(
                        imageRes = R.drawable.img_no_internet,
                        message = stringResource(
                            R.string.search_no_internet
                        ),
                    )
                }

                SearchState.ServerError -> {
                    SearchPlaceholder(
                        imageRes = R.drawable.img_server_error,
                        message = stringResource(
                            R.string.search_server_error
                        ),
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchHeader(
    hasFilters: Boolean,
    onFilterClick: () -> Unit,
) {
    val filterDescription = stringResource(R.string.search_filters)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.SearchHeaderHeight),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.search_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )

        IconButton(
            onClick = onFilterClick,
            modifier = Modifier.semantics {
                contentDescription = filterDescription
            },
        ) {
            LocalIcon(
                icon = if (hasFilters) {
                    IconName.FilterFilled
                } else {
                    IconName.FilterEmpty
                },
                tint = if (hasFilters) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
            )
        }
    }
}

@Composable
private fun SearchInput(
    query: String,
    onQueryChanged: (String) -> Unit,
    onClearClick: () -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val clearDescription = stringResource(R.string.search_clear)

    BasicTextField(
        value = query,
        onValueChange = onQueryChanged,
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.SearchFieldHeight)
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(Dimens.CornerRadius),
            ),
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            color = MaterialTheme.colorScheme.onSurface,
        ),
        cursorBrush = SolidColor(
            MaterialTheme.colorScheme.primary
        ),
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search,
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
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
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (query.isEmpty()) {
                        Text(
                            text = stringResource(R.string.search_hint),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.outline,
                        )
                    }

                    innerTextField()
                }

                if (query.isNotEmpty()) {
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
                } else {
                    Box(
                        modifier = Modifier.padding(
                            horizontal = Dimens.PaddingLarge,
                        ),
                        contentAlignment = Alignment.Center,
                    ) {
                        LocalIcon(
                            icon = IconName.Search,
                        )
                    }
                }
            }
        },
    )
}

@Composable
private fun SearchInitial() {
    Image(
        painter = painterResource(R.drawable.img_search_initial),
        contentDescription = null,
        modifier = Modifier
            .widthIn(max = Dimens.SearchIllustrationWidth)
            .fillMaxWidth()
            .height(Dimens.SearchIllustrationHeight),
        contentScale = ContentScale.Fit,
    )
}

@Composable
private fun SearchLoading() {
    CircularProgressIndicator(
        modifier = Modifier.size(Dimens.LoaderSize),
        color = MaterialTheme.colorScheme.primary,
        strokeWidth = Dimens.LoaderStrokeWidth,
    )
}

@Composable
private fun SearchResults(
    state: SearchState.Content,
    onJobClick: (String) -> Unit,
    onLoadNextPage: () -> Unit,
) {
    val listState = rememberLazyListState()
    val jobsCount by rememberUpdatedState(state.jobs.size)

    val shouldLoadNext by remember(listState) {
        derivedStateOf {
            val lastVisibleItemIndex =
                listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index

            lastVisibleItemIndex != null &&
                jobsCount > 0 &&
                lastVisibleItemIndex >= jobsCount - 1
        }
    }

    LaunchedEffect(shouldLoadNext, state.jobs.size) {
        if (
            shouldLoadNext &&
            state.hasNextPage &&
            !state.isNextPageLoading
        ) {
            onLoadNextPage()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SearchCounter(
            text = pluralStringResource(
                R.plurals.search_found,
                state.found,
                state.found,
            ),
        )

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {
            items(
                items = state.jobs,
                key = { job -> job.id },
            ) { job ->
                JobCard(
                    job = job,
                    onClick = onJobClick,
                )
            }

            if (state.isNextPageLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = Dimens.PaddingLarge),
                        contentAlignment = Alignment.Center,
                    ) {
                        SearchLoading()
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchEmpty() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SearchCounter(
            text = stringResource(
                R.string.search_empty_counter
            ),
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center,
        ) {
            SearchPlaceholder(
                imageRes = R.drawable.img_search_empty,
                message = stringResource(
                    R.string.search_empty_message
                ),
            )
        }
    }
}

@Composable
private fun SearchPlaceholder(
    imageRes: Int,
    message: String,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .widthIn(max = Dimens.SearchErrorIllustrationWidth)
                .fillMaxWidth()
                .height(Dimens.SearchErrorIllustrationHeight),
            contentScale = ContentScale.Fit,
        )

        Spacer(
            modifier = Modifier.height(
                Dimens.SearchErrorTextSpacing
            ),
        )

        Text(
            text = message,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun SearchCounter(
    text: String,
) {
    Box(
        modifier = Modifier
            .padding(vertical = Dimens.PaddingMedium)
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(
                    Dimens.SearchCounterCornerRadius
                ),
            )
            .padding(
                horizontal = Dimens.SearchCounterHorizontalPadding,
                vertical = Dimens.SearchCounterVerticalPadding,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onPrimary,
        )
    }
}
