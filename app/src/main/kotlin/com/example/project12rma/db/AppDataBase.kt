package com.example.project12rma.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [BreedEntity::class], version = 1)
abstract class AppDataBase: RoomDatabase(){
    abstract fun breedDao(): BreedDao
}
