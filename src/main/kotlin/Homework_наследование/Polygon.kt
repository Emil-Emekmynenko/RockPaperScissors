package com.emil.Homework_наследование

open class Polygon(
    numberOfSides: Int,
    val colorOfSides: String
): GeometricFigure(
    numberOfSides
) {
    override fun printNumberOfSides() {
        println("Количество сторон: $numberOfSides, цвет сторон: $colorOfSides")
    }
}