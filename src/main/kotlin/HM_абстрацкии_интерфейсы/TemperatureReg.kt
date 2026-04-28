package com.emil.HM_абстрацкии_интерфейсы

abstract class TemperatureReg : ProgrammableHardware(),TemperatureRegulatable,Openable{
    override val maxTemperature: Int
        get() = 100

    override fun setTemperature(temp: Int) {
        if (temp > maxTemperature) println("Норм темпа")
        else println("Темпа так себе")
    }

    override fun open() {
        println("Оборудование открыто")
    }

    override fun close() {
        println("Оборудование закрыто")
    }

}