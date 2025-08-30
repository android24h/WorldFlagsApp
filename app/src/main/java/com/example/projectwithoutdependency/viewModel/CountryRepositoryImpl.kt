package com.example.projectwithoutdependency.viewModel

import com.example.projectwithoutdependency.data.models.CountriesItemItem
import com.example.projectwithoutdependency.remote.ApiService

class CountryRepositoryImpl(val apiService: ApiService):CountryRepository {
    override suspend fun fetchCountries(): List<CountriesItemItem> = apiService.getApiService()
}