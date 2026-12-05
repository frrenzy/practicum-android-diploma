package ru.practicum.android.diploma.details.domain

import kotlinx.coroutines.flow.Flow
import ru.practicum.android.diploma.common.domain.models.JobDetail

interface DetailInteractor {
    fun getDetail(jobId: String): Flow<SearchResult>
}

sealed interface SearchResult {
    data class Success(val job: JobDetail) : SearchResult
    data class Error(val message: String) : SearchResult
}
