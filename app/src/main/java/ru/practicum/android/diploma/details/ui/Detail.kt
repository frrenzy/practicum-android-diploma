package ru.practicum.android.diploma.details.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.ui.components.Header
import ru.practicum.android.diploma.common.ui.components.IconButton
import ru.practicum.android.diploma.common.ui.components.IconName
import ru.practicum.android.diploma.common.ui.components.Loader
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.details.presentation.DetailViewModel
import ru.practicum.android.diploma.details.presentation.DetailViewModel.State
import ru.practicum.android.diploma.details.ui.components.Contacts
import ru.practicum.android.diploma.details.ui.components.Description
import ru.practicum.android.diploma.details.ui.components.Employer
import ru.practicum.android.diploma.details.ui.components.Skills
import ru.practicum.android.diploma.details.ui.components.Terms
import ru.practicum.android.diploma.details.ui.components.Title

@Composable
private fun Error() {
    Column(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.img_no_job_detail),
            contentDescription = null,
            modifier = Modifier.size(328.dp, 223.dp)
        )
    }
}

@Composable
private fun Toolbar(url: String, onBackClick: () -> Unit) {
    Header(titleId = R.string.job, onBackClick = onBackClick) {
        val viewModel = koinViewModel<DetailViewModel>()

        val isLiked by viewModel.isLiked.collectAsState()

        val (likeIcon, tint) = when (isLiked) {
            true -> Pair(IconName.HeartFilled, MaterialTheme.colorScheme.error)
            false -> Pair(IconName.HeartEmpty, MaterialTheme.colorScheme.onSurface)
        }

        IconButton(icon = IconName.Share, tint = MaterialTheme.colorScheme.onSurface) {
            viewModel.shareJob(url)
        }

        IconButton(icon = likeIcon, tint = tint) {
            viewModel.onLike()
        }
    }
}

@Composable
private fun Job(job: JobDetail, onBackClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Toolbar(url = job.url, onBackClick = onBackClick)

        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.ScreenPadding)
                .verticalScroll(rememberScrollState())
        ) {
            Title(name = job.name, salary = job.salary)
            Employer(employer = job.employer, address = job.address, area = job.area)
            Terms(experience = job.experience, schedule = job.schedule, employment = job.employment)
            Description(description = job.description)
            Skills(skills = job.skills)
            Contacts(contacts = job.contacts)
        }
    }
}

@Composable
fun Detail(jobId: String, onBackClick: () -> Unit) {
    val viewModel = koinViewModel<DetailViewModel>()

    LaunchedEffect(jobId) {
        viewModel.load(jobId)
    }

    val state by viewModel.job.collectAsState()

    when (state) {
        is State.Loading -> Loader()
        is State.Error -> Error()
        is State.Data -> Job((state as State.Data).job) { onBackClick() }
    }
}
