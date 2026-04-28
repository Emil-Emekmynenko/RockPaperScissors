package com.emil.HM_абстрацкии_интерфейсы

class FridgeNT: TemperatureReg(), LightEmitting {
    override fun emitLight() {
        println("Включает свет")
    }

    override fun completeLiteEmission() {
        println("Делает полную облегчённую эмиссию")
    }

    override fun programAction(action: String) {
        if (!isOn){
            super.programAction(action)
        } else {
            println("Оборудование не включено")
        }
    }
}