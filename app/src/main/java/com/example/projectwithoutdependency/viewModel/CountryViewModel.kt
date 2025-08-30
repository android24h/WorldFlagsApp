package com.example.projectwithoutdependency.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectwithoutdependency.data.models.CountriesItemItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel

class CountryViewModel @Inject constructor(val countryRepository: CountryRepository) : ViewModel() {
    private val _countries = MutableStateFlow<List<CountriesItemItem>>(emptyList())
    val countries: StateFlow<List<CountriesItemItem>> = _countries

    init {
        fetchCountries()
    }

    fun fetchCountries(){
        viewModelScope.launch {
            try {
                _countries.value=countryRepository.fetchCountries()

            }catch (e:Exception){
                Log.d("LOG","Error is:${e.message}")
            }
        }
    }

}