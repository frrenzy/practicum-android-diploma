package ru.practicum.android.diploma.details.domain.impl

import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.details.domain.DetailInteractor
import ru.practicum.android.diploma.details.domain.DetailRepository
import ru.practicum.android.diploma.details.domain.SearchResult

class DetailInteractorImpl(private val repository: DetailRepository) : DetailInteractor {
    override suspend fun getDetail(jobId: String): SearchResult =
        with(repository.getDetail(jobId)) {
            when (this) {
                is NetworkResource.Success -> SearchResult.Success(data)
                else -> SearchResult.Error("Ошибка сервера")
            }
        }
}
