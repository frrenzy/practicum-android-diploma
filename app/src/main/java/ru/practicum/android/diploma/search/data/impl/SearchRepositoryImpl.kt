package ru.practicum.android.diploma.search.data.impl

import kotlinx.coroutines.CancellationException
import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.dto.JobSearchRequest
import ru.practicum.android.diploma.search.data.dto.JobSearchResponse
import ru.practicum.android.diploma.search.data.mapper.toDomain
import ru.practicum.android.diploma.search.data.network.RetrofitNetworkClient
import ru.practicum.android.diploma.search.domain.api.SearchRepository
import ru.practicum.android.diploma.search.domain.models.SearchException
import ru.practicum.android.diploma.search.domain.models.SearchResult

class SearchRepositoryImpl(
    private val networkClient: NetworkClient,
) : SearchRepository {

    override suspend fun searchJobs(
        text: String,
    ): NetworkResource<SearchResult> {
        val response = networkClient.searchJobs(
            JobSearchRequest(text = text)
        )

        return when {
            response.resultCode == RetrofitNetworkClient.ok &&
                response is JobSearchResponse -> {
                try {
                    NetworkResource.Success(
                        data = response.toDomain()
                    )
                } catch (exception: CancellationException) {
                    throw exception
                } catch (exception: RuntimeException) {
                    NetworkResource.Error(error = exception)
                }
            }

            response.resultCode == RetrofitNetworkClient.noInternet -> {
                NetworkResource.Error(
                    error = SearchException.NoInternet()
                )
            }

            else -> {
                NetworkResource.Error(
                    error = SearchException.ServerError()
                )
            }
        }
    }
}
