package com.example.sis5

import retrofit2.http.GET

interface ApiService {


    @GET("api/breeds/image/random")
    suspend fun getFoxImage(): DogResponse
}