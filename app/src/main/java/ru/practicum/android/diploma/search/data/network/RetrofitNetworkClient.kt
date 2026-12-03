package ru.practicum.android.diploma.search.data.network

import okio.IOException
import ru.practicum.android.diploma.common.util.InternetConnectionService
import ru.practicum.android.diploma.common.util.Response
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.dto.JobDetailRequest
import ru.practicum.android.diploma.search.data.dto.JobSearchRequest

class RetrofitNetworkClient(
    private val vacanciesService: VacanciesAPIService,
    private val internetConnectionService: InternetConnectionService
) : NetworkClient {
    override suspend fun searchJobs(dto: JobSearchRequest): Response {
        if (!internetConnectionService.isInternetAvailable()) {
            return Response().apply { resultCode = noInternet }
        }

        try {
            val queryMap = buildMap {
                dto.salary?.let { put("salary", it.toString()) }
                dto.onlyWithSalary?.let { put("only_with_salary", it.toString()) }
            }
            val response = vacanciesService.search(queryMap)

            return response.apply { resultCode = ok }
        } catch (_: IOException) {
            return Response().apply { resultCode = noInternet }
        } catch (_: Throwable) {
            return Response().apply { resultCode = error }
        }
    }

    override suspend fun getJobDetail(dto: JobDetailRequest): Response {
        if (!internetConnectionService.isInternetAvailable()) {
            return Response().apply { resultCode = noInternet }
        }

        try {
            val response = vacanciesService.getDetail(dto.id)

            return response.apply { resultCode = ok }
        } catch (_: Throwable) {
            return Response().apply { resultCode = error }
        }
    }

    companion object {
        const val ok = 200
        const val error = 500
        const val noInternet = 501
    }
}
