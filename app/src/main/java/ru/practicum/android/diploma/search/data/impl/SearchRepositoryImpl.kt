package ru.practicum.android.diploma.search.data.impl

import kotlinx.coroutines.CancellationException
import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.noInternet
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.ok
import ru.practicum.android.diploma.search.data.dto.JobSearchRequest
import ru.practicum.android.diploma.search.data.dto.JobSearchResponse
import ru.practicum.android.diploma.search.data.mapper.toDomain
import ru.practicum.android.diploma.search.domain.api.SearchRepository
import ru.practicum.android.diploma.search.domain.models.SearchFilters
import ru.practicum.android.diploma.search.domain.models.SearchResult

class SearchRepositoryImpl(
    private val networkClient: NetworkClient,
) : SearchRepository {

    override suspend fun searchJobs(
        text: String,
        filters: SearchFilters,
        page: Int,
    ): NetworkResource<SearchResult> {
        val response = networkClient.searchJobs(
            JobSearchRequest(
                text = text,
                salary = filters.salary,
                onlyWithSalary = filters.onlyWithSalary.takeIf { it },
                page = page,
            )
        )

        return when (response.resultCode) {
            ok if response is JobSearchResponse -> {
                try {
                    NetworkResource.Success(
                        data = response.toDomain()
                    )
                } catch (exception: CancellationException) {
                    throw exception
                } catch (_: RuntimeException) {
                    NetworkResource.Error(
                        errorMessage = "mapping error"
                    )
                }
            }

            noInternet -> NetworkResource.NetworkError

            else -> {
                NetworkResource.Error(
                    errorMessage = "server error"
                )
            }
        }
    }
}
