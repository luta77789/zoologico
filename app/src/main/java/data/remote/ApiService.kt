package com.example.billetera.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("es/animales")
    suspend fun getAnimals(): List<AnimalDto>

    @GET("es/animales/{id}")
    suspend fun getAnimalDetail(@Path("id") id: Int): AnimalDetailDto
}