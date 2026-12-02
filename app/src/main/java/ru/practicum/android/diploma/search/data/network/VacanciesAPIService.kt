package ru.practicum.android.diploma.search.data.network

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.QueryMap
import ru.practicum.android.diploma.search.data.dto.JobDetailResponse
import ru.practicum.android.diploma.search.data.dto.JobSearchResponse

interface VacanciesAPIService {
    @GET("vacancies")
    suspend fun search(@QueryMap options: Map<String, String>): JobSearchResponse

    @GET("vacancies/{id}")
    suspend fun getDetail(@Path("id") id: String): JobDetailResponse
}
