package com.example.firstapp

data class ProductDto(
    val id:Int,
    val name: String,
    val description: String?,
    val price: Double,
    val category: String?,
    val image_url: String?

)