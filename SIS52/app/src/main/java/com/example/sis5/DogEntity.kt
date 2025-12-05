package com.example.sis5

import androidx.room.Entity
import androidx.room.PrimaryKey




@Entity(tableName = "dog_cache")
data class DogEntity(
    val imageUrl: String,
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0
)