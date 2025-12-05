package com.example.sis4

import retrofit2.http.GET

data class DogResponse(val message: String, val status: String)

interface ApiService {
    @GET("breeds/image/random")
    suspend fun getRandomDog(): DogResponse
}
