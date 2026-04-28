package com.emil.HW_ошибки

fun main() {
    /*
Задание 1. Воспроизвести фрагменты кода, которые могут привести к возникновению исключений:
NullPointerException
ArrayIndexOutOfBoundsException
ClassCastException
NumberFormatException
IllegalArgumentException
IllegalStateException
OutOfMemoryError
StackOverflowError

Задание 2. Оберни все вызовы из предыдущего задания
в блок try-catch и создай для каждого типа ошибки свой catch блок

Задание 3. Оберни все вызовы из предыдущего задания
в блок try-catch с одним блоком catch для любого
типа исключений (Throwable). Внутри блока catch,
используя when, напиши для каждого исключения вывод
в консоль специфического сообщения, подходящего под каждый из типов.

Задание 4. Создай свой тип исключения в отдельном файле,
наследуемый от AssertionError и принимающий текст.
Выброси это исключение в main

Задание 5. Создай свой тип исключения в отдельном файле,
наследуемый от RuntimeException и принимающий
ArrayIndexOutOfBoundsException тип в качестве аргумента.
Напиши код, который спровоцирует выброс ArrayIndexOutOfBoundsException,
перехвати его с помощью try-catch и в блоке catch выведи сообщение
в консоль и сделай выброс своего типа исключения.

     */
//
//    val text: String? = null
//
//    // Ошибка: NullPointerException
//
//    try {
//        val text2 = text!!.length
//    } catch (e: NullPointerException) {
//        println("NullPointerException - не правильное приведение типов")
//    }
//    val array = arrayOf("w")
//    try {
//        array[1]
//    } catch (e: ArrayIndexOutOfBoundsException) {
//        println("ArrayIndexOutOfBoundsException - не верно выбран индекс")
//    }
//
//    try {
//        array[0].toInt()
//    } catch (e: NumberFormatException) {
//        println("NumberFormatException - не верно приведён тип")
//    }
//
//    val isConnected = false
//
//    try {
//        // Выбрасываем исключение если состояние неверное
//        check(isConnected)
//    } catch (e: Throwable) {
//        println("IllegalStateException - не верное состояние")
//    }
//
//    try {
//        val str = "String" as Int
//    } catch (e: Throwable) {
//        println("ClassCastException")
//    }
//
//    try {
//        val int = "er".toDouble()
//    } catch (e: Throwable) {
//        println("IllegalArgumentException")
//    }
//
//    try {
//        val hugeArray = IntArray(Int.MAX_VALUE)
//    } catch (e: OutOfMemoryError) {
//        println("OutOfMemoryError - попытка выделить больше памяти, чем доступно")
//    }
//
//    fun infiniteRecursion() {
//        infiniteRecursion() // Вызывает сама себя без условия выхода
//    }
//
//    try {
//        infiniteRecursion()
//    } catch (e: VirtualMachineError) {
//        println("StackOverflowError - когда происходит зацикленный вызов каких либо действий")
//    }
    // Задание 3

//        fun infiniteRecursion() {
//        infiniteRecursion() // Вызывает сама себя без условия выхода
//    }
//    val text: String? = null
//    try {
//        val array = arrayOf("w")
//        array[1]
//        val hugeArray = IntArray(Int.MAX_VALUE)
//        infiniteRecursion()
//        val str = "String" as Int
//        val text2 = text!!.length
//    } catch (e : Throwable){
//        when(e){
//            is NullPointerException -> println("NullPointerException")
//            is OutOfMemoryError -> println(EmilError("Выброси это исключение в main"))
//            is VirtualMachineError -> println("VirtualMachineError")
//            is EmilError -> println(EmilError("Выброси это исключение в main"))
//            is ArrayIndexOutOfBoundsException -> println(EmilErrorArrayIndexOutOfBoundsException("Я в шоке"))
//            else -> println("Throwable")
//        }
//    }

    //Задание 5

    try {
        val array = arrayOf("w")
        array[1]
    } catch (e : ArrayIndexOutOfBoundsException){
        println(e)
        throw EmilErrorArrayIndexOutOfBoundsException("Моё исключение", ArrayIndexOutOfBoundsException())
    }
}