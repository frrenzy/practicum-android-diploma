package ru.practicum.android.diploma.details.domain

import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.util.NetworkResource

interface DetailRepository {
    suspend fun getDetail(jobId: String): NetworkResource<JobDetail>
}
