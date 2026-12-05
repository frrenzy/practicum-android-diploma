package ru.practicum.android.diploma.details.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.ui.components.IconName
import ru.practicum.android.diploma.common.ui.components.LocalIcon
import ru.practicum.android.diploma.common.ui.theme.Dimens
import ru.practicum.android.diploma.details.presentation.DetailViewModel
import ru.practicum.android.diploma.details.presentation.DetailViewModel.State
import ru.practicum.android.diploma.details.ui.components.Contacts
import ru.practicum.android.diploma.details.ui.components.Description
import ru.practicum.android.diploma.details.ui.components.Employer
import ru.practicum.android.diploma.details.ui.components.Skills
import ru.practicum.android.diploma.details.ui.components.Terms
import ru.practicum.android.diploma.details.ui.components.Title
import ru.practicum.android.diploma.details.ui.components.Toolbar

@Composable
private fun Loading() {
    val infiniteTransition = rememberInfiniteTransition(label = "infinite_spin")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "spin_angle"
    )

    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
        LocalIcon(
            icon = IconName.Loader,
            size = 32.dp,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.rotate(angle)
        )
    }
}

@Composable
private fun Error() {
    Column(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.no_job_detail),
            contentDescription = null,
            modifier = Modifier.size(328.dp, 223.dp)
        )
    }
}

@Composable
private fun Job(job: JobDetail, onBackClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Toolbar(url = job.url) { onBackClick() }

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
        is State.Loading -> Loading()
        is State.Error -> Error()
        is State.Data -> Job((state as State.Data).job) { onBackClick() }
    }
}
