package com.emil.HW_дженерики

import kotlin.time.Duration


// 1 задание
fun <K,V> toMap(keys: List<K>, values: List<V>): Map<K,V> {
    val map = mutableMapOf<K,V>()
    var count = 0
    count = if (keys.size > values.size) {
        values.size
    }
    else keys.size

    for (i in 0 until count ){
        map[keys[i]] = values[i]
    }

    return map
}

// 2 задание
/*
Напишите функцию getMiddleElement<T>(list: List<T>): T?,
которая будет возвращать средний элемент списка, если он существует.
*/

fun <T>getMiddleElement(list: List<T>): T?{
    if (list.size % 2 == 0) return null
    val result = list.size / 2
    return list[result]
}

/*
Напишите класс ListHolder, который будет
хранить список элементов типа T и иметь метод для добавления и получения всех элементов.
 */
// 3 задание

class ListHolder<T>(private val list: List<T>){

    fun getAllElements(){
        for (i in list){
            println(i)
        }
    }
}

/*
Создайте интерфейс Mapper<T, R>,
который будет определять метод для преобразования элементов типа T в элементы типа R.
 */
// 4 Задание

interface Mapper<T, R>{
    fun maps(arg: T): R

    fun toMapList(arg: List<T>): List<R>
}

/*
Создай класс PhrasesToListOfStrings и имплементируй интефрейс
Mapper с типами String и List<String>. Метод преобразования должен разбивать
входящую строку по символу пробела и возвращать список из полученных слов.
 */
// 5 задание

class PhrasesToListOfStrings: Mapper<String,List<String>> {
    override fun maps(arg: String): List<String> {
        return arg.split(" ")
    }

    override fun toMapList(arg: List<String>): List<List<String>> {
        return arg.map { maps(it) }
    }
}

/*
Добавь к интерфейсу Mapper ещё один метод, который будет
преобразовывать список элементов типа T в список элементов
типа R. Реализуй этот метод в классе PhrasesToListOfStrings
 с аналогичной механикой.
 */
// 6 задание

/*
Напишите интерфейс Validator<T>, который будет проверять значение типа T
на соответствие определенным условиям и возвращать
булево значение (успешная или неуспешная проверка).
 */
// 7 задание

interface Validator<T>{
    fun check(arg: T): Boolean
}

/*
Создай класс StringValidator и имплементируй интерфейс Validator с типом String?.
 Реализуй проверку, что строка не является null,
 не пустая и не состоит из одних пробелов.
*/
// 8 задание

class StringValidator: Validator<String?> {
    override fun check(arg: String?): Boolean {
        return !arg.isNullOrEmpty() && arg.isNotBlank()
    }
}

/*
Создай класс OddValidator и имплементируй интерфейс
Validator типизированный по Int.
Реализуй проверку, что число чётное.
 */
// 9 задание
class OddValidator: Validator<Int> {
    override fun check(arg: Int): Boolean {
        return arg % 2 == 0
    }
}

/*
Создай класс ListValidator
    - с дженериком, ограниченным типом Number
    - имплементируй интерфейс Validator
    - типизированный по типу List с nullable типом дженерика класса
    - Реализуй проверку:
        что ни один элемент списка не является null
        Ни один элемент приведённый к типу Double не равен 0.0

 */
// 10 задание
class ListValidator<T: Number> :  Validator<List<T?>> {

    override fun check(arg: List<T?>): Boolean {
        return !arg.contains(null) && !arg.map { it?.toDouble() }.contains(0.0)
    }
}

fun main() {
//    val listK = listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15)
//    val listV = listOf("a","b","c","d")
//    println(toMap(listK,listV))
//    println(getMiddleElement(listK))
//    val listHolder = ListHolder(listK)
//    listHolder.getAllElements()
    val stringValidator = StringValidator()
    println(stringValidator.check("   "))

    val oddValidator = OddValidator()
    println(oddValidator.check(0))

    Seasons.SUMMER.printInfo()
    Seasons.SPRING.printInfo()

    println( Seasons.detektSeason("ук"))


}

enum class Seasons(val nameFirstMonthSeason: String, val isVolatileDuration: Boolean = false) {
    SUMMER("Июнь"),
    WINTER("Декабрь",true),
    SPRING("Март"),
    AUTUMN("Сентябрь");

    fun printInfo(){
        println("В $this первый месяц $nameFirstMonthSeason ${if (isVolatileDuration) "сезон с изменямой продолжительностью" else "сезон неизменен"}")
    }
    companion object {
        fun detektSeason(nameFirstMonth: String): Seasons{
            return Seasons.entries.filter { it.nameFirstMonthSeason == nameFirstMonth}.firstOrNull() ?: throw IllegalStateException("Попробуй ещё раз")
        }
    }
}