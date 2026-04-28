package com.emil.HM_расширение

import kotlin.math.abs
import kotlin.math.absoluteValue

/*
Задание 1
Тренируемся составлять сигнатуру функции расширяющей класс.
Можешь проявить свою творческую жилку и в коде функции что-нибудь сделать с входящими данными,
чтобы вернуть итоговый результат или распечатать его, если нет возвращаемого типа.
 */

//а
fun Array<Number>.fun1(): Pair<Number, Number> {
    return Pair(this.size, this.lastIndex)
}

//b
fun Char?.fun2(arg1: Int, arg2: Int, arg3: Boolean) {}

//c
fun <T> MutableList<T>.fun3(arg4: T?, arg5: Int): T? {
    return null
}

//d
fun <T> Map<T, List<T>>?.fun3(arg1: Int): Map<String, T?>? {
    return null
}

//e
fun Long?.fun4(): String {
    return ""
}

/*
Задание 2

 */

/*
Задание 3
Переворот элементов пары
Реализуйте метод расширения revert для класса Pair,
который меняет местами первый и второй элементы пары.
Метод должен возвращать новую пару с перевернутыми элементами.
Протестируйте эту функцию на различных парах значений, в том числе null.

 */

fun <T, R> Pair<T, R>.revert(): Pair<R, T> {
    return Pair(this.second, this.first)
}
/*
Задача 4: Проверка допустимого отклонения числа
Реализуйте метод расширения within для класса Number,
который проверяет, что текущее число отклоняется от
эталонного не более допустимого значения. Метод принимает
два параметра: other — число для сравнения и deviation —
максимально допустимое отклонение. Метод должен возвращать true,
если разница между текущим числом и числом для сравнения
не превышает заданное отклонение.
Протестируйте функцию на разных типах чисел. Для получения отклонения,
у разницы чисел нужно вызвать свойство absoluteValue.

 */

fun Number.within(other: Number, deviation: Number): Boolean {
    return (this.toDouble() - other.toDouble()).absoluteValue >= deviation.toDouble()
}

/*
Задача 6: Собери пидмаркоз!
Напиши метод расширения строки, который будет принимать
список имён пользователей и выводить в консоли эту строку
побуквенно в столбик: имя автора и букву под ним.


 */

fun String.pidmarkoz(listName: List<String>) {
    var i = 0
    val nevMutableList = listName.toMutableList()
    while (i <= this.length - 1) {
        if ((nevMutableList.size) <= i) {
            nevMutableList += listName
            println("${nevMutableList[i]}: \n${this[i]}")
        } else {
            println("${nevMutableList[i]}: \n${this[i]}")
        }
        i++
    }
}

fun main() {
//    val c = Pair(5, "fin")
//    println(c.revert())
//    val a = 5.6f
//    val b = 3
//
//    val d = println(a.within(2, 5.23423))

//    val f = "ПИДМАРКОЗ!wefwefwef"
//    f.pidmarkoz(listOf("Павел", "Андрей", "Лорд", "Чмоня", "Бык", "Боба","Маня"))

    val str: Any = "str"
    println(str as String)

    if (str is Int) {
        println(str)
    } else println("$str - не является числом")

    println( str as? Int ?: "Не число вообще")

    val abc: Any = listOf("St","Df","KD")
    if (abc is List<*>) {
        for (item in abc){
            when(item){
                is String -> println("dwdce")
                is Int -> println("sdcwdc")
                else -> println("sdcdsc")
            }
        }
    }

}

