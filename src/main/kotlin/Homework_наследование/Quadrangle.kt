package com.emil.Homework_наследование

class Quadrangle(
    numberOfSides: Int,
    colorOfSides: String,
    val sideA: Int,
    val sideB: Int,
    val sideC: Int,
    val sideD: Int
) : Polygon(numberOfSides = 4, colorOfSides)
{
    fun perimeter(): Int = sideA + sideB + sideC + sideD
}