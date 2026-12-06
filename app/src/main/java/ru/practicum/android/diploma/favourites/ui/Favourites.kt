package ru.practicum.android.diploma.favourites.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.JobCard
import ru.practicum.android.diploma.common.ui.components.JobCard
import ru.practicum.android.diploma.common.ui.components.Loader
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.favourites.presentation.FavouritesViewModel
import ru.practicum.android.diploma.favourites.presentation.FavouritesViewModel.State

@Composable
private fun FavouritesHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.SearchHeaderHeight),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = stringResource(R.string.favourites),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
private fun Empty() {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.img_favourites_empty),
            contentDescription = null,
            modifier = Modifier.size(328.dp, 223.dp)
        )

        Spacer(
            modifier = Modifier.height(
                Dimens.SearchErrorTextSpacing
            ),
        )

        Text(
            text = stringResource(R.string.favourites_empty),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun JobList(
    jobs: List<JobCard>,
    onJobClick: (jobId: String) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(jobs) { job ->
            JobCard(job = job, onClick = onJobClick)
        }
    }
}

@Composable
fun Favourites(onJobClick: (jobId: String) -> Unit) {
    val viewModel = koinViewModel<FavouritesViewModel>()

    LaunchedEffect(Unit) {
        viewModel.load()
    }

    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Dimens.ScreenPadding)
    ) {
        FavouritesHeader()

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is State.Loading -> Loader()
                is State.Empty -> Empty()
                is State.Data -> JobList(
                    jobs = (state as State.Data).jobs,
                    onJobClick = onJobClick
                )
            }
        }
    }
}
