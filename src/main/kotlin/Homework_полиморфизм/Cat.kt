package com.emil.Homework_полиморфизм

class Cat : Animal() {
    override fun makeSound(sound: String) {
        println("$sound${Colors.PURPLE}")
    }
}