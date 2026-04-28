package com.emil.HM_абстрацкии_интерфейсы

abstract class ProgrammableHardware : PowerEquipment(false),Programmable {
    override fun execute() {
        println("Выполнение процесса")
    }

    override fun programAction(action: String) {
        println("Настраиваю оборудование на действие $action")
    }

}
