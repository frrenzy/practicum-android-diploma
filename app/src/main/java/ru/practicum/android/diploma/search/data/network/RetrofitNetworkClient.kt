package ru.practicum.android.diploma.search.data.network

import ru.practicum.android.diploma.common.util.Response
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.dto.JobDetailRequest
import ru.practicum.android.diploma.search.data.dto.JobSearchRequest


class RetrofitNetworkClient(private val vacanciesService: VacanciesAPIService) : NetworkClient {
    override suspend fun searchJobs(dto: JobSearchRequest): Response {
        try {
            val queryMap = buildMap {
                dto.salary?.let { put("salary", it.toString()) }
                dto.onlyWithSalary?.let { put("only_with_salary", it.toString()) }
            }
            val response = vacanciesService.search(queryMap)

            return response.apply { resultCode = 200 }
        } catch (_: Throwable) {
            return Response().apply { resultCode = 500 }
        }
    }

    override suspend fun getJobDetail(dto: JobDetailRequest): Response {
        try {
            val response = vacanciesService.getDetail(dto.id)

            return response.apply { resultCode = 200 }
        } catch (_: Throwable) {
            return Response().apply { resultCode = 500 }
        }
    }
}
