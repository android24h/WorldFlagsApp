package com.example.projectwithoutdependency.remote

import com.example.projectwithoutdependency.data.models.CountriesItemItem
import retrofit2.http.GET

interface ApiService {
    @GET("countries")
    suspend fun getApiService(): List<CountriesItemItem>
}