package com.example.projectwithoutdependency.viewModel

import com.example.projectwithoutdependency.data.models.CountriesItemItem

interface CountryRepository {
    suspend fun fetchCountries(): List<CountriesItemItem>
}