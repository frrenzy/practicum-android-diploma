package ru.practicum.android.diploma.search.data.network

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okio.IOException
import ru.practicum.android.diploma.common.util.InternetConnectionService
import ru.practicum.android.diploma.common.util.Response
import ru.practicum.android.diploma.search.data.NetworkClient
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.error
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.noInternet
import ru.practicum.android.diploma.search.data.NetworkClient.Companion.ok
import ru.practicum.android.diploma.search.data.dto.JobDetailRequest
import ru.practicum.android.diploma.search.data.dto.JobSearchRequest

class RetrofitNetworkClient(
    private val vacanciesService: VacanciesAPIService,
    private val internetConnectionService: InternetConnectionService
) : NetworkClient {

    override suspend fun searchJobs(dto: JobSearchRequest): Response =
        withContext(Dispatchers.IO) {
            if (!internetConnectionService.isInternetAvailable()) {
                return@withContext Response().apply {
                    resultCode = noInternet
                }
            }

            try {
                val queryMap = buildMap {
                    dto.text?.let {
                        put("text", it)
                    }
                    dto.salary?.let {
                        put("salary", it.toString())
                    }
                    dto.onlyWithSalary?.let {
                        put("only_with_salary", it.toString())
                    }
                    put("page", dto.page.toString())
                }

                val response = vacanciesService.search(queryMap)

                response.apply {
                    resultCode = ok
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (_: IOException) {
                Response().apply {
                    resultCode = noInternet
                }
            } catch (_: Throwable) {
                Response().apply {
                    resultCode = error
                }
            }
        }

    override suspend fun getJobDetail(dto: JobDetailRequest): Response {
        if (!internetConnectionService.isInternetAvailable()) {
            return Response().apply { resultCode = noInternet }
        }

        return try {
            val response = vacanciesService.getDetail(dto.id)

            response.apply { resultCode = ok }
        } catch (e: Throwable) {
            Response().apply { resultCode = error }
        }
    }
}
