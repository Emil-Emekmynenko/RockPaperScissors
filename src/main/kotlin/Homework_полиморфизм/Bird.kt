package com.emil.Homework_полиморфизм

class Bird : Animal() {
    override fun makeSound(sound: String) {
        println("$sound${Colors.PURPLE}")
    }
}