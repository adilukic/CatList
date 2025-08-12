package com.example.project12rma.db.di

import com.example.project12rma.db.AppDataBase
import com.example.project12rma.db.BreedDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {
    @Singleton
    @Provides
    fun provideDatabase (builder: AppDatabaseBuilder): AppDataBase{
        return builder.build()
    }
    @Provides
    fun provideBreedDao(db: AppDataBase): BreedDao = db.breedDao()
}