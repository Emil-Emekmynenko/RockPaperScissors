package com.emil.Homework_полиморфизм

open class Cart(private val idItem: MutableMap<String, Int>) {
    fun addToCart(itemId: String){
//        if(!idItem.keys.contains(itemId)){
//            println("Нет такого товара")
//            return idItem
//        }
        idItem[itemId] = (idItem[itemId] ?: 0) + 1
        for ((k, v) in idItem){
            println("$k = $v")
        }
    }
    fun addToCart(itemId: String, amount: Int){
        if(!idItem.keys.contains(itemId)){
            idItem[itemId] = amount
        } else idItem[itemId] = (idItem[itemId] ?: 0) + amount
    }
    fun addToCart(map: Map<String,Int>){
        for ((k,v) in map){
            idItem[k] = (idItem[k] ?: v) + v
        }
    }
    fun addToCart(list: List<String>){
        for (i in list){
            idItem[i] = (idItem[i] ?: 0) + 1
        }
    }

}

//fun main() {
//    val cart = Cart(mutableMapOf("молоко" to 3, "яблоко" to 2))
//    cart.addToCart("яблоко")
//    cart.addToCart("соль")
//
//}