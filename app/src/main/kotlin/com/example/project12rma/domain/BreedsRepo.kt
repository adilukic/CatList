package com.example.project12rma.domain

import kotlinx.coroutines.flow.Flow


interface BreedsRepo {
    suspend fun getAllBreeds() : List<Breed>
    suspend fun getBreed(breedId: String) : Breed
    suspend fun getBreedImageUrl(id: String): String?
    suspend fun refreshBreedsFromApi()
    fun observeAllBreeds(): Flow<List<Breed>>
}