package com.example.firstapp
import androidx.compose.runtime.mutableStateListOf
object ShopStorage {
    val cart= mutableStateListOf<Product>()
    fun addCart(product: Product){
        if (cart.none{ it.id==product.id}){
            cart.add(product)
        }
    }
}