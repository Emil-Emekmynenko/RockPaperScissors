package com.emil.Homework_class

import java.security.PrivateKey

class Concert(
    val nameGroup: String,
    val placeConcert: String,
    val priceTicket: Int,
    val hallCapacity: Int,
    private var quantityTicketsSold: Int = 0
) {
    fun informationAboutTheConcert(){
        println("Будет выступать группа $nameGroup \n" +
                "Место проведения $placeConcert \n" +
                "Цена за билет $priceTicket руб.\n" +
                "Вместимость зала $hallCapacity")
    }
        fun byTicket(count: Int): Int{
            quantityTicketsSold += count
            println("Осталось билетов - ${hallCapacity - quantityTicketsSold}")
            return quantityTicketsSold
        }
}