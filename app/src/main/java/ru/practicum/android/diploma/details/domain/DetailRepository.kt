package ru.practicum.android.diploma.details.domain

import kotlinx.coroutines.flow.Flow
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.util.NetworkResource

interface DetailRepository {
    fun getDetail(jobId: String): Flow<NetworkResource<JobDetail>>
}
