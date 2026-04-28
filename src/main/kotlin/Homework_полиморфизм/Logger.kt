package com.emil.Homework_полиморфизм

import java.lang.Exception

class Logger {
    companion object {
        const val INFO = "INFO"
        const val WARNING = "WARNING"
        const val ERROR = "ERROR"
        const val DEBUG = "DEBUG"
    }

    fun log(message: String) {
        println("$message - ${Prefix().info}")
    }

    fun log(message: String, prefix: String) {
        if (prefix == Prefix().error) {
            println("$message - ${Prefix().error}")
        } else println("$message - ${Prefix().warning}")
    }

    fun log(listMessage: List<String>) {
        for (i in listMessage) {
            println("$i - ${Prefix().info}")
        }
    }

    fun log(messageException: Exception) {
        println("${messageException.message} - ${Prefix().error}")
    }
}