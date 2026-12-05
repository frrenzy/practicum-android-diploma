package ru.practicum.android.diploma.details.domain.impl

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.details.domain.DetailInteractor
import ru.practicum.android.diploma.details.domain.DetailRepository
import ru.practicum.android.diploma.details.domain.SearchResult

class DetailInteractorImpl(private val repository: DetailRepository) : DetailInteractor {
    override fun getDetail(jobId: String): Flow<SearchResult> =
        repository.getDetail(jobId).map {
            when (it) {
                is NetworkResource.Success -> SearchResult.Success(it.data)
                else -> SearchResult.Error("Ошибка сервера")
            }
        }
}
