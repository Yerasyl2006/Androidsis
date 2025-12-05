package com.example.sis5

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DogDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDog(dog: DogEntity)


    @Query("SELECT * FROM dog_cache ORDER BY id DESC LIMIT 1")
    suspend fun getLastDog(): DogEntity?
}