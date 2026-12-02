package ru.practicum.android.diploma.search.data

import ru.practicum.android.diploma.common.util.Response
import ru.practicum.android.diploma.search.data.dto.JobDetailRequest
import ru.practicum.android.diploma.search.data.dto.JobSearchRequest

interface NetworkClient {
    suspend fun searchJobs(dto: JobSearchRequest): Response
    suspend fun getJobDetail(dto: JobDetailRequest): Response
}
