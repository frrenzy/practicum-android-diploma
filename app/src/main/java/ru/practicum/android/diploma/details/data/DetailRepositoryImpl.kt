package ru.practicum.android.diploma.details.data

import ru.practicum.android.diploma.common.data.converters.JobConverter
import ru.practicum.android.diploma.common.domain.models.JobDetail
import ru.practicum.android.diploma.common.util.NetworkResource
import ru.practicum.android.diploma.details.domain.DetailRepository
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.noInternet
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.ok
import ru.practicum.android.diploma.search.data.dto.JobDetailDto
import ru.practicum.android.diploma.search.data.dto.JobDetailRequest

class DetailRepositoryImpl(private val networkClient: NetworkClient, private val converter: JobConverter) :
    DetailRepository {
    override suspend fun getDetail(jobId: String): NetworkResource<JobDetail> {
        val response = networkClient.getJobDetail(JobDetailRequest(jobId))

        return when (response.resultCode) {
            ok if response is JobDetailDto -> {
                val model = converter.map(response)
                NetworkResource.Success(model)
            }

            noInternet -> NetworkResource.NetworkError
            else -> NetworkResource.Error("Ошибка")
        }
    }
}
