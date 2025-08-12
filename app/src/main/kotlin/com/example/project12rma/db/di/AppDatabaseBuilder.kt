package com.example.project12rma.db.di

import android.content.Context
import androidx.room.Room
import com.example.project12rma.db.AppDataBase
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AppDatabaseBuilder @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun build(): AppDataBase{
        return Room.databaseBuilder(
            context,
            AppDataBase::class.java,
            "rma.db"
        )
            .build()
    }
}