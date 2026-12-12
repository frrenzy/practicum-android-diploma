package ru.practicum.android.diploma.details.domain

import ru.practicum.android.diploma.common.domain.models.JobDetail

interface DetailInteractor {
    suspend fun getDetail(jobId: String): SearchResult
}

sealed interface SearchResult {
    data class Success(val job: JobDetail) : SearchResult
    data class Error(val message: String) : SearchResult
}
