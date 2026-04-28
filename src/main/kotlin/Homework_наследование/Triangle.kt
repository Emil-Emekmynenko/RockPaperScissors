package com.emil.Homework_наследование

class Triangle(
    numberOfSides: Int,
    colorOfSides: String,
    val cornerA: Int,
    val cornerB: Int,
    val cornerC: Int

) : Polygon(numberOfSides, colorOfSides)
{
    fun sumCorners(): Int = cornerA + cornerB + cornerC
}