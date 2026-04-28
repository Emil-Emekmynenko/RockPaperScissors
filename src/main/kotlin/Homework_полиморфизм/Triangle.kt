package com.emil.Homework_полиморфизм

class Triangle(private val base: Double, private val height: Double) : Shape() {
    override fun area(): Double {
        return 0.5 * base * height
    }
}