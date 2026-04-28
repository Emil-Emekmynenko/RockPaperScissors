package com.emil.Homework_class

class Rack(
    val shelves: MutableList<Shelf>,
    val maxCountShelf: Int
) {
    /*
    Добавление Полки (addShelf):
    Добавляет новую полку в стеллаж.
    Возвращает true, если полка была успешно добавлена или
    false если стеллаж уже заполнен или была попытка добавить полку которая уже установлена.
     */

    fun addShelf(shelf: Shelf): Boolean {
        if (shelves.contains(shelf)) {
            println("Такая полка уже есть")
            return false
        }
        return if (shelves.size <= maxCountShelf){
            println("Полка была успешно добавлена")
            true
        } else {
            println("Стеллаж уже заполнен")
            false
        }
    }
    /*
    Удаление Полки (removeShelf):
        Принимает индекс полки для удаления.
        Удаляет полку по указанному индексу.
        Возвращает true, если полка была успешно удалена или false если она не существует.
     */
    fun removeShelf(indexShelf: Int): Boolean {
        return if (shelves.indices.contains(indexShelf)){
            shelves.removeAt(indexShelf)
            println("Полка с индексом $indexShelf удалена")
            true
        } else {
            println("Полка с индексом $indexShelf не существует")
            false
        }
    }

    /*
    Добавление Предмета (addItem):
        Добавляет предмет на самую свободную полку.
        Возвращает true, если предмет успешно добавлен,
        и false, если на всех полках недостаточно места.

        🔹 filter — отбирает нужные элементы
        🔹 sortedByDescending — сортирует по убыванию
        🔹 maxByOrNull — находит максимум по условию
        🔹 addItem() должен возвращать true/false, а не падать с исключением
     */

    fun addItem(nameItem: String): Boolean {
        val newListShelf = shelves.filter { it.canAccommodate(nameItem)}
        return if (newListShelf.isEmpty()) {
            println("На полках недостаточно места")
            false
        } else {
            val sorter = newListShelf.sortedByDescending { it.currentCapacity}
            sorter[0].addItem(nameItem)
            true
        }
    }
    /*
Проверка наличия предмета на полке:
    Возвращает true если предмет есть на одной из полок

 */
    fun isContainsShelfItem(nameItem: String): Boolean{
        for(self in shelves){
            if(self.isContains(nameItem)){
                println("Предмет найден")
                return true
            }
        }
        println("Предмет не найден")
        return false
    }
    /*
    Удаление Предмета (removeItem):
        Находит и удаляет предмет с любой полки.
        Возвращает true, если предмет был удален, и false,
        если такой предмет не найден.
     */

    fun removeItem(nameItem: String): Boolean {
        for (self in shelves) {
            if (self.isContains(nameItem)) {
                println("Предмет найден и удален")
                self.removeItem(nameItem)
                return true
            }
        }
        println("Предмет не найден")
        return false
    }
    /*
    Получение списка полок:
        Возвращает неизменяемый список полок

     */
    fun listShelf() = shelves.toList()

    /*
    Печать Содержимого (printContents):
    Выводит в консоль информацию о каждой полке: индекс, вместимость,
    оставшуюся вместимость, список предметов. Информацию выводить
    в наглядном читаемом виде

     */
    fun printContents(){
        shelves.forEach{
            println(
            "Индекс полки: ${shelves.indexOf(it)}\n" +
                    "Вместимость полки: ${it.capacity}\n" +
                    "Оставшаяся вместимость: ${it.currentCapacity}\n" +
                    "Список предметов ${it.items}"
        )
        println()
        }
    }


}

fun main() {
    val shelf1 = Shelf(20, mutableListOf("яблоко", "груша"))
    val shelf2 = Shelf(59, mutableListOf("лимон", "банан", "ананас"))
    val shelf3 = Shelf(4, mutableListOf("пиво", "водка", "жвачка", "презики"))
    val shelves = Rack(mutableListOf( shelf1,shelf2,shelf3), 60)
    shelves.printContents()
}