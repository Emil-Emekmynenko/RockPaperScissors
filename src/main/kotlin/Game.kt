package com.emil

fun main() {
    val options = arrayOf("Rock","Paper","Scissors")
    val getChoice = getGameChoice(options)
}
fun getGameChoice(optionParam: Array<String>) =
    optionParam[(optionParam.size * Math.random()).toInt()]

