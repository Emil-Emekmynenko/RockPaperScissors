package com.emil.Homework_полиморфизм

fun main() {
    val circle = Circle(3.0)
    val square = Square(56.0)
    val triangle = Triangle(5.0,5.0)
    val listShape: List<Shape> = listOf(circle,square,triangle)

    for (i in listShape){
        println(i.area())
    }
    val inkjetPrinter = InkjetPrinter()
    inkjetPrinter.printColored("sdfsd sdfsdf sdfsdf",Colors.PURPLE)
}