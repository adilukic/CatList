package com.example.project12rma.di

import com.example.project12rma.api.BreedApi
import com.example.project12rma.db.BreedDao
import com.example.project12rma.domain.Breed
import com.example.project12rma.domain.BreedRepoImpl
import com.example.project12rma.domain.BreedsRepo
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.ExperimentalSerializationApi
import javax.inject.Singleton
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private val contentType = "application/json".toMediaType()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("x-api-key", "0141d743-34f7-4c7d-9c0b-7da3c966d7f0")
                    .build()
                chain.proceed(request)
            }
            .build()
    }

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
    }
    @Provides
    @Singleton
    fun provideRetrofit(json: Json, client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.thecatapi.com/v1/")
            .addConverterFactory(json.asConverterFactory(contentType))
            .client(client)
            .build()
    }
    @Provides
    @Singleton
    fun provideBreedApiService(retrofit: Retrofit): BreedApi {
        return retrofit.create(BreedApi::class.java)
    }
    @Provides
    @Singleton
    fun provideBreedsRepo(
        api: BreedApi,
        dao: BreedDao
    ): BreedsRepo {
        return BreedRepoImpl(api,dao)
    }
}