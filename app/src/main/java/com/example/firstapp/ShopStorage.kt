package com.example.firstapp
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf

object ShopStorage {
    val cart= mutableStateListOf<Product>()
    val quantities= mutableStateMapOf<Int,Int>()
    fun addCart(product: Product){
        if (cart.none{ it.id==product.id}){
            cart.add(product)
            quantities[product.id]=1
        }
    }
    fun removeFromCart(id:Int){
        cart.removeAll{it.id==id}
        quantities.remove(id)
    }
    fun getQuantity(id: Int):Int{
        return quantities[id]?:1
    }
    fun increase(id:Int){
        quantities[id]=getQuantity(id)+1
    }
    fun decrease(id:Int){
        if(getQuantity(id)>1) {
            quantities[id]=getQuantity(id)-1
        }
    }
}