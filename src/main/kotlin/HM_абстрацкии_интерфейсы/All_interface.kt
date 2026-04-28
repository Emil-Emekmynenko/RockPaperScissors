package com.emil.HM_абстрацкии_интерфейсы

import java.io.InputStream

interface Powerable { //включение
    fun powerOn()
    fun powerOff()
}

interface Openable { //открывающийся
    fun open()
    fun close()
}

interface WaterContainer { //Контейнер для воды
    val capacity: Int
    fun fillWater(amount: Int)
    fun getWater(amount: Int)
}

interface TemperatureRegulatable { //регулятор температуры
    val maxTemperature: Int
    fun setTemperature(temp: Int)
}

interface WaterConnection { // необходим коннект с водой
    fun connectToWaterSupply()
    fun getWater(amount: Int)
}

interface AutomaticShutdown { // автоматическое отключение
    val sensorType: String
    val maxSensoredValue: Int
    fun startMonitoring()
}

interface Drainable { //дреннаж для воды
    fun connectToDrain()
    fun drain()
}

interface Timable { // Расписание
    fun setTimer(time: Int)
}

interface BatteryOperated { // Работает от батареи

    fun getCapacity(): Double
    fun replaceBattery()
}

interface Mechanical {// Механический
    fun performMechanicalAction()
}

interface LightEmitting { // Подсветка
    fun emitLight()
    fun completeLiteEmission()
}

interface SoundEmitting { //музыкальный
    fun setVolume(volume: Int)
    fun mute()
    fun playSound(stream: InputStream)
}

interface Programmable { // программируемый
    fun programAction(action: String)
    fun execute()
}

interface Movable { // Подвижный
    fun move(direction: String, distance: Int)
}

interface Cleanable { // Очищающийся
    fun clean()
}

interface Rechargeable { // Перезаряжаемый
    fun getChargeLevel(): Double
    fun recharge()
}