package ru.practicum.android.diploma.details.data

import android.util.Log
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.details.data.network.NetworkConverter
import ru.practicum.android.diploma.details.domain.DetailRepository
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.noInternet
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.ok
import ru.practicum.android.diploma.search.data.dto.JobDetailDto
import ru.practicum.android.diploma.search.data.dto.JobDetailRequest

class DetailRepositoryImpl(private val networkClient: NetworkClient, private val converter: NetworkConverter) :
    DetailRepository {
    override fun getDetail(jobId: String): Flow<NetworkResource<JobDetail>> = flow {
        val response = networkClient.getJobDetail(JobDetailRequest(jobId))
        Log.d("HUI", "getDetail: $response")
        val resource = when (response.resultCode) {
            ok if (response is JobDetailDto) -> {
                val model = converter.from(response)
                NetworkResource.Success(model)
            }

            noInternet -> NetworkResource.NetworkError
            else -> NetworkResource.Error("Ошибка")
        }

        emit(resource)
    }
}
