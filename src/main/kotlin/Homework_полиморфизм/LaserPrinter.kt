package com.emil.Homework_полиморфизм

class LaserPrinter : Printer() {
    override fun print(str: String) {
        val result = str.split(" ")
        for (i in result){
            println(i)
        }
    }
}
