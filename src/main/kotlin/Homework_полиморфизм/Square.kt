package com.emil.Homework_полиморфизм

class Square(private val side: Double): Shape() {
    override fun area(): Double {
        return side * side
    }
}