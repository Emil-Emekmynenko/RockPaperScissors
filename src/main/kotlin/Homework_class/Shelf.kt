package com.emil.Homework_class

class Shelf(
    val capacity: Int,
    var items: MutableList<String>
) {
    val currentCapacity: Int
        get() = capacity - items.joinToString("").length // get() эта функция позволяет заново пересчитывать значение переменной, при каждом действии
    /*
    Добавление Предмета (addItem):
Принимает название предмета.
Проверяет, поместится ли предмет на полку, учитывая длину его названия и текущее заполнение полки.
Возвращает true и добавляет предмет, если есть место. В противном случае возвращает false.
     */
    fun addItem(name: String): Boolean {
        val lengthItem = items.joinToString("").length
        return if((lengthItem + name.length) <= capacity) {
            println("Продукт добавлен на полку")
            items.add(name)
            println("Осталось места $currentCapacity")
            true
        } else {
            println("Продукт не добавлен на полку, количество превышает на " +
                    "${(lengthItem + name.length) - capacity} мест")
            false
        }
    }
    /*
    Удаление Предмета (removeItem):
    Принимает название предмета.
    Удаляет предмет, если он найден на полке.
    Возвращает true, если предмет был удален, и false, если такой предмет не найден.
     */

    fun removeItem(name: String): Boolean{
        return if (items.contains(name)) {
            println("Объект был удалён")
            items.remove(name)
            true
        } else {
            println("Предмет $name не найден")
            false
        }
    }

    /*
    Проверка Вместимости (canAccommodate):
    Принимает название предмета.
    Определяет, вместится ли предмет на полку.
    Возвращает true, если предмет вместится, и false, если места недостаточно.
     */

    fun canAccommodate(name: String): Boolean{
        return if (name.length > currentCapacity) {
            println("Предмет вместится")
            true
        } else {
            println("Предмет не вместится")
            false
        }
    }

    /*
    Проверка наличия предмета:
    Принимает название предмета
    Возвращает true если такой предмет есть

     */

    fun isContains(name: String) =
        if (items.contains(name)){
            println("Предмет <$name> есть")
            true
        } else{
            println("Предмета <$name> нет")
            false
        }

    /*
    Получение списка предметов:
        Возвращает неизменяемый список предметов

     */

    fun list() = items.toList()

}

//fun main() {
//    val shelf = Shelf(30, mutableListOf("wedfwe","wefwef"))
//    val sads = listOf("wefwef","wefwefqw")
//
//    shelf.addItem("ererferferferf")
//    shelf.addItem("asfufuyfufuyf")
//
//    shelf.isContains("ererfwerferferf")
//
//    println(sads.indices)
//
//}