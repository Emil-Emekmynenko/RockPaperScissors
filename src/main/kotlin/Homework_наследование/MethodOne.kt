package com.emil.Homework_наследование

class MethodOne: Materials() {
    fun addMaterialToBottomContainer(material: String){
        val number = MethodOne()
        val newList = number.addMaterial(material)
        println(newList)
    }
}

fun main() {
    val classOne = MethodOne()
    classOne.addMaterialToBottomContainer("ererv")
}