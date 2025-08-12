package com.example.project12rma.api

import android.media.audiofx.DynamicsProcessing
import com.example.project12rma.mapper.BreedResponse
import com.example.project12rma.mapper.ImageResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface BreedApi {
    @GET("breeds")
    suspend fun getAllBreeds(): List<BreedResponse>
    @GET("images/search")
    suspend fun getImageForBreed(
        @Query("breed_ids") breedId: String,
        @Query("limit") limit: Int = 1
    ): List<ImageResponse>
}