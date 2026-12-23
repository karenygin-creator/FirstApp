package com.example.firstapp

import retrofit2.http.GET

interface ApiService {
    @GET("products/")
    suspend fun getProducts(): List<ProductDto>
}