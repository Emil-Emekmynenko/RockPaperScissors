package com.emil.Homework_полиморфизм

class Dog : Animal() {
    override fun makeSound(sound: String) {
        println("$sound${Colors.PURPLE}")
    }
}