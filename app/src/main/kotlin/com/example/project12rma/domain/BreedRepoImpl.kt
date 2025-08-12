package com.example.project12rma.domain

import android.util.Log
import com.example.project12rma.api.BreedApi
import com.example.project12rma.db.BreedDao
import com.example.project12rma.mapper.toDomain
import com.example.project12rma.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.collections.firstOrNull


class BreedRepoImpl @Inject constructor(
    private val api: BreedApi,
    private val dao: BreedDao
) : BreedsRepo {
    override suspend fun getAllBreeds(): List<Breed> {
        return dao.getAll().map { it.map { it.toDomain() } }.first()
    }

    override suspend fun getBreed(breedId: String): Breed {
        return dao.getAll().map { it.first { it.id == breedId } }.first().toDomain()
    }

    override suspend fun getBreedImageUrl(id: String): String? {
        val images = api.getImageForBreed(breedId = id)
        return images.firstOrNull()?.url
    }
    override suspend fun refreshBreedsFromApi() {
        val breeds = api.getAllBreeds()
        Log.d("BreedRepo", "Fetched ${breeds.size} breeds from API")
        dao.upsertAll(breeds.map { it.toDomain().toEntity() })
    }

    override fun observeAllBreeds(): Flow<List<Breed>> {
        return dao.getAll().map { it.map { it.toDomain() } }
    }
}