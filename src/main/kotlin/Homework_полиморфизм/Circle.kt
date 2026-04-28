package com.emil.Homework_полиморфизм

import kotlin.math.PI

class Circle(private val rad: Double) : Shape() {
    override fun area(): Double {
        return PI * rad * rad
    }
}