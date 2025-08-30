package com.example.projectwithoutdependency.module

import com.example.projectwithoutdependency.remote.ApiService
import com.example.projectwithoutdependency.viewModel.CountryRepository
import com.example.projectwithoutdependency.viewModel.CountryRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun getApiClient(): ApiService {
        return Retrofit.Builder()
            .baseUrl("https://www.apicountries.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideRepositoryImpl(apiService: ApiService): CountryRepository {
        return CountryRepositoryImpl(apiService)
    }

}



