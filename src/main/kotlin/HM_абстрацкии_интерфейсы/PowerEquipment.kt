package com.emil.HM_абстрацкии_интерфейсы

abstract class PowerEquipment(val isOn: Boolean) : Powerable{
    override fun powerOff() {
        println("Оборудование выключено")
        !isOn
    }

    override fun powerOn() {
        println(" Оборудование включено")
        isOn
    }
}

class Container<T>(val item: T)

class PairBox<K,V>(val arg1 : K, val arg2: V)
