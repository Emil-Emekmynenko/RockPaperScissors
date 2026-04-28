package com.emil.Homework_наследование

class Circle(
    numberOfSides: Int,
    val lengthOfSide: Int
    ) :GeometricFigure(numberOfSides)
{
    override fun printNumberOfSides() {
        println(numberOfSides * lengthOfSide)
    }
}