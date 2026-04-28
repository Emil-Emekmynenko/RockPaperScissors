package com.emil.Homework_полиморфизм

class InkjetPrinter : Printer(){
    override fun print(str: String) {
        val result = str.split(" ")
        for (i in result){
        printColored(str, Colors.BLUE)
        }
    }
    fun printColored(text: String, color: String, background: String = ""){
        println("$color$background$text${Colors.RESET}")
    }
}