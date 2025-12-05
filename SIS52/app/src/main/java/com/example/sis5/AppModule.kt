package com.example.sis5

import android.content.Context
import androidx.room.Room

object AppModule {

    @Volatile
    private var database: DogDatabase? = null

    fun provideDatabase(context: Context): DogDatabase {

        return database ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                DogDatabase::class.java,
                "dog_db"
            ).fallbackToDestructiveMigration()
                .build()

            database = instance
            instance
        }
    }
}