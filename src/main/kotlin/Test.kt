package com.emil

const val CONST = "Автотестировщик"

fun const() {
    println(CONST)
}

fun sqrInt(list: List<Int>): Double{
    require(list.isNotEmpty()){"Список не может быть пустым"}
    return list.average()
}

fun listInt(list: List<String>, num: Int): List<String> {
    require(list.isNotEmpty()){"Список не может быть пустым"}
    return list.filter { it.length >= num }
}

fun main() {
//    println("------------Задание 1------------")
//    val result1 = fun(){ println(CONST) }
//    val result2: () -> Unit = { println(CONST) }
//    val result3 = { println(CONST) }
//    result1()
//    result2()
//    result3()
//
//    println("------------Задание 2------------")
//
//    val result4 = fun(list: List<Int>): Double {
//        require(list.isNotEmpty()){"Список не может быть пустым"}
//        return list.average()
//    }
//
//    val result5: (List<Int>) -> Double = {it ->
//        require(it.isNotEmpty()){"Список не может быть пустым"}
//        it.average()
//    }
//
//    val result6 = {arg1: List<Int> ->
//        require(arg1.isNotEmpty()){"Список не может быть пустым"}
//        arg1.average()
//    }
//    val resultAnd = listOf(1,2,3,4,5)
//    val resultAnd2: List<Int> = listOf(0)
//    println(result4(resultAnd2))
//    println(result5(resultAnd))
//    println(result6(resultAnd))
//
//    println("------------Задание 3------------")
//
//    val result7 = fun(list: List<String>, num: Int): List<String> {
//        require(list.isNotEmpty()){"Список не может быть пустым"}
//        return list.filter { it.length >= num }
//    }
//
//    val result8: (List<String>, Int) -> List<String> = {list, num ->
//        require(list.isNotEmpty()){"Список не может быть пустым"}
//        list.filter { it.length >= num }
//    }
//
//    val result9: (List<String>, Int) -> List<String> = {list, num ->
//        require(list.isNotEmpty()){"Список не может быть пустым"}
//        list.filter { it.length >= num }
//    }
//    val resultStr = listOf("Слон", "Обезьяна", "Бык", "Як")
//    println(result7(resultStr, 3))
//    println(result8(resultStr, 4))
//    println(result9(resultStr, 5))
//
//    println("------------Задание 4------------")
//
//    fun bigNum(num: Int): Int {
//        require(num >= 0){"Такое число не подходит"}
//        var count = 0
//        val result = num.toString().forEach {
//            count += it.digitToInt()
//        }
//
//        return count
//    }
//    println(bigNum(123456))
//
//    val result10 = fun(num: Int): Int {
//        require(num >= 0){"Такое число не подходит"}
//        var count = 0
//        val result = num.toString().forEach {
//            count += it.digitToInt()
//        }
//        return count
//    }
//
//    val result11: (Int) -> Int = { it ->
//        require(it >= 0){"Такое число не подходит"}
//        var count = 0
//        val result = it.toString().forEach {
//            count += it.digitToInt()
//        }
//        count
//    }
//
//    val result12 = {num: Int ->
//        require(num >= 0){"Такое число не подходит"}
//        var count = 0
//        val result = num.toString().forEach {
//            count += it.digitToInt()
//        }
//        count
//
//    }
//    println("------------Задание 5------------")
//
//    fun List<Int>.num(): List<Int>{
//        return this.distinct()
//    }
//
//    val result13 =  fun List<Int>.(): List<Int>{
//        return this.distinct()
//    }
//
//    val result14: (List<Int>) -> List<Int> = {
//        it.distinct()
//    }
//
//    fun withAllure(block: () -> Unit){
//        block()
//    }
//    withAllure{ println("Hello")}
//
//    fun Map<String,Int>.newMap(num: Int): List<String> {
//        require(num >= 0){"$num не должен быть пустым"}
//        val listResult = this.entries.filter {
//            (key, value) -> key.length < value && key.length > num
//        }.map { it.key }
//        if (listResult.isEmpty()) throw IllegalStateException("Список пустой")
//        return listResult
//    }
//
//    val anonymFun = fun Map<String,Int>.(num: Int): List<String> {
//        require(num >= 0){"$num не должен быть пустым"}
//        val listResult = this.entries.filter {
//                (key, value) -> key.length < value && key.length > num
//        }.map { it.key }
//        if (listResult.isEmpty()) throw IllegalStateException("Список пустой")
//        return listResult
//    }
//
//    val lymdaFunction: Map<String, Int>.(Int) -> List<String> = {
//        require(it >= 0){"$it не должен быть пустым"}
//        val listResult = this.entries.filter {
//                (key, value) -> key.length < value && key.length > it
//        }.map { it.key }
//        if (listResult.isEmpty()) throw IllegalStateException("Список пустой")
//        listResult
//    }
//
//    println(anonymFun(mapOf("popop" to 5, "dercerc" to 2, "3wefefef" to 9), 2))
//    println((mapOf("popop" to 5, "dercerc" to 2, "3wefefef" to 9).newMap(6)))
//
//    //1
//    val fun1: () -> Unit = { println()}
//    //2
//    val fun2: (Int) -> String = {it.toString()}
//    //3
//    val fun3: (Int.(String) -> Boolean) -> Unit = { println() }
//    //4
//    val fun4: (Double,Double) -> Boolean = {arg1,arg2 ->
//        arg1 == arg2
//    }
//    //5
//    fun <T> num5(arg1: (T) -> List<T>){}
//    //6
//    val fun6: (String) -> ((Int)-> Boolean) = { {it>0} }
//    //7
//    val fun8: (List<Int>,
//               Set<String>,
//               (List<Int>, Set<String>) -> Map<String, Int>
//            ) -> Unit
//    //8
//    val fun9: (Int, (Int)->String) -> String = {arg1, arg2
//        -> arg2(arg1)
//    }
//    //9
//    val gun10: ()->()->Unit = { {println()} }
//
//    // Задания на разработку кода
//
//    //1
//    /*
//    Напишите функцию filterStrings, которая принимает список строк и функцию-фильтр,
//     оставляющую только строки,
//     удовлетворяющие условию
//     (то-есть принимающая строку и возвращающая булево значение).
//      Функция должна вернуть результат фильтрации исходного списка строк.
//     */
//    val filterStrings: (List<String>,(String)->Boolean) -> List<String> = {
//        arg1,arg2 -> arg1.filter(arg2)
//    }
//
//    val arg1 = listOf("Aboba", "sdfef", "eervrev","Aboba")
//    val arg2: (String) -> Boolean = {it == "Aboba"}
//    println(filterStrings(arg1,arg2))
//
//    //2
//    /*
//    Создайте функцию applyToNumbers, которая принимает список чисел и функцию,
//    преобразующую каждое число в другое число
//    (те-есть принимающая число и возвращающая число).
//    Функция должна вернуть результат преобразования исходного списка чисел.
//     */
//    val applyToNumbers: (List<Number>, (Number) -> Number) -> List<Number> = {
//        arg3, arg4 -> arg3.map(arg4)
//    }
//
//    val arg3 = listOf(1,2,3,4,5,6,7)
//    val arg4:  (Number) -> Number = {
//        it.toInt() * it.toInt()
//    }
//    println(applyToNumbers(arg3,arg4))
//
//    //3
//    /*
//    Реализуйте функцию sumByCondition,
//    которая принимает список чисел и функцию,
//    определяющую условие для включения числа в сумму.
//    Функция должна вернуть сумму чисел, прошедших проверку.
//     */
//    val sumByCondition: (List<Int>, (Int) -> Boolean) -> Int = {
//        arg5,arg6 -> arg5.filter(arg6).sum()
//    }
//
//    val arg5 = listOf(1,2,3,4,5,6,7)
//    val arg6:  (Int) -> Boolean = {
//        it % 2 == 0
//    }
//    println(sumByCondition(arg5,arg6))
//    //4
//    /*
//    Напишите функцию combineAndTransform,
//    которая принимает две коллекции одного типа и
//    функцию для их объединения и преобразования в одну
//    коллекцию другого типа.
//    Функция должна вернуть результат преобразования (коллекцию второго типа)
//     */
//
//    fun <T,R>combineAndTransform(
//        arg7: List<T>,
//        arg8: List<T>,
//        arg9: (List<T>,List<T>) -> List<R>): List<R> = arg9(arg7,arg8)
//
//    val arg7 = listOf(1,2,3,4,5)
//    val arg8 = listOf(6,7,8,9,10)
//    val arg9: (List<Int>, List<Int>) -> List<String> = {
//            arg1,arg2 -> arg1.map { it.toString() } + arg2.map { it.toString() }
//    }
//
//    println(combineAndTransform(arg7, arg8, arg9))
//
//    class User {
//        var name = ""
//        var age = 0
//    }
//    val user = User().apply {
//        name = "Эмиль"
//        age = 32
//    }
//    println("${user.name}, ${user.age}")

    /*
    Задание 1. Функция высшего порядка.

Создайте функцию timeTracker, которая принимает другую
функцию в качестве аргумента и измеряет время её выполнения.
Функция timeTracker должна возвращать затраченное время в миллисекундах.
Для измерения времени используйте System.currentTimeMillis()
до и после выполнения переданной функции.

Для проверки результата можно выполнить в
ней например такой ресурсоёмкий код:

val myFunction = {
    val list = List(10000000) { (0..10000).random() }
    list.sorted()
}


     */
    val list = mutableListOf(1, 2, 3).also {
        println("Список перед изменением: $it")
    }.apply {
        add(4)
    }
    println(list)

    fun timeTracker(arg: ()->Unit):Long{
        val start = System.currentTimeMillis()
        arg()
        val end = System.currentTimeMillis()
        return end - start
    }

    val myFunction = {
        val list4 = List(10000000) { (0..10000).random() }
        list.sorted()
    }
    println(timeTracker { myFunction() })

    /*
    Задания для работы со scope функциями
    Давайте создадим два класса, которые будут использоваться в заданиях
    для демонстрации работы scope функций с преобразованием объектов
    и инициализацией или обновлением полей.
    Классы будут представлять собой Person и Employee,
    где Employee может быть создан на основе данных класса Person.
    Классы для демонстрации

    class Person(val name: String, val age: Int) {
    var email: String = ""
    }

    class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
    }

    Задание 2: Использование apply для инициализации объекта Employee
    Создайте объект Employee и используйте apply для
    инициализации его полей email и department.

     */

    val employee = Employee("Emil",30,"QA").apply {
        email = "mimi@.ru"
        department = "QA"
    }
    println(employee.email)

    /*
    Задание 3: Использование also для логирования
    Создайте функцию, принимающую объект Person и выводящую информацию об
    объекте в консоль в красивом, отформатированном виде.
    Создайте объект Person и используйте also для печати
    данных в консоль с помощью метода который только что создали.
     */

    val person = Person("Emil", 30)
    person.also { println("name: ${person.name}, age: ${person.age}") }

    /*
    Задание 4: Использование with для преобразования Person в Employee
    Создайте объект класса Person. Используйте функцию with,
     чтобы создать из этого объекта Employee, указав дополнительно
     должность. Возвращаемым значением должен быть новый объект Employee.

     */

    val newPerson = Person("Emil", 30)

    val newEmployee: Employee = with(newPerson){
        Employee(this.name,this.age,"QA").apply {
            email = "wefwe"
            department = "QA"
        }
    }

    /*
    Задание 5: Использование run для преобразования и инициализации Employee
    Создайте объект класса Person.
    Используйте функцию run, чтобы инициализировать объект Employee,
    добавить ему email и department с помощью apply,
    вернуть инициализированный объект.
     */
    val person2 = Person("Emil", 30)


    val newEmployee2: Employee = person2.run {
        Employee(this.name,this.age,"QA").apply {
            email = "wefwe"
            department = "QA"
        }
    }
    /*
    Задание 6: Использование let для безопасного преобразования Person в Employee
    Создайте функцию, которая принимает объект класса Person?, который может быть null.
    В функции используйте функцию let для создания Employee, только если объект Person не null.
    В противном случае возвращается null
     */

    val person3 = Person("Emil", 30)

    fun nullPerson(arg: Person?): Employee?{
        return arg?.let {
            Employee(it.name,it.age,"QA").apply {
                email = it.email
                department = "QA"
            }
        }
    }

}

