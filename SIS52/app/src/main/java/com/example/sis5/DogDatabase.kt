package com.example.sis5

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [DogEntity::class], version = 2)
abstract class DogDatabase : RoomDatabase() {
    abstract fun dogDao(): DogDao
}