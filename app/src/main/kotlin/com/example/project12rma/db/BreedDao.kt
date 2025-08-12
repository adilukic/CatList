package com.example.project12rma.db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface BreedDao {
    @Query("SELECT * FROM breeds")
    fun getAll(): Flow<List<BreedEntity>>
    @Upsert
    suspend fun upsertAll(breeds: List<BreedEntity>)
}