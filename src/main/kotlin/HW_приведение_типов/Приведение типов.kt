package com.emil.HW_приведение_типов

/*
Задача 1
Напишите функцию analyzeDataType, принимающую параметр типа Any.
Функция должна определить тип аргумента и вывести соответствующее сообщение:
Для строки: "Это строка: [значение]".
Для целого числа: "Это целое число: [значение]".
Для списка: "Это список, количество элементов: [количество]".
Для словаря: "Это словарь, количество пар: [количество]".
Для остальных типов: "Неизвестный тип данных".
Используйте оператор is для проверки типов.

 */

fun analyzeDataType(arg: Any) {
    when (arg) {
        is String -> println("Это строка: $arg.")
        is Int -> println("Это целое число: $arg.")
        is List<*> -> println("Это список, количество элементов: ${arg.size}.")
        is Map<*, *> -> println("Это словарь, количество пар: ${arg.keys.size}.")
        else -> println("Неизвестный тип данных")
    }
}

/*
Задача 2
Создайте функцию safeCastToList, принимающую параметр типа Any
и возвращающую размер списка, если аргумент можно безопасно привести к типу List.
В случае неудачного приведения функция должна возвращать -1.
Используйте as? для безопасного приведения типа.
 */

fun safeCastToList(arg: Any): Int {
    return (arg as? List<*>)?.size ?: -1
}

/*
Задача 3
Создайте функцию getStringLengthOrZero,
которая принимает параметр типа Any? и возвращает длину строки,
 если аргумент можно привести к типу String.
 В случае, если аргумент равен null или не является строкой,
 функция должна возвращать 0.

 */
fun getStringLengthOrZero(arg: Any?): Int {
    return (arg as? String)?.length ?: 0
}
/*
Задача 4
Создайте функцию, которая принимает параметр типа Any.
Функция гарантированно ожидает число
(в виде числа или строки, например 4 или 4.2 или “4.2”)
и должна вернуть квадрат этого числа. Если придёт число,
его нужно возвести в квадрат, если придёт строка,
то его нужно преобразовать в число через функцию toDouble() и возвести в квадрат.
 */

/*
Задача 4
Создайте функцию, которая принимает параметр типа Any.
Функция гарантированно ожидает число (в виде числа или строки,
например 4 или 4.2 или “4.2”) и должна вернуть квадрат этого числа.
Если придёт число, его нужно возвести в квадрат, если придёт строка,
то его нужно преобразовать в число через функцию toDouble() и возвести в квадрат.
 */

fun analyzeDataType2(arg: Any): Double {
    return when (arg) {
        is String -> {
            val squared = arg.toDoubleOrNull() ?: 0.0
            return squared * squared
        }
        is Number -> arg.toDouble() * arg.toDouble()
        else -> 0.0
    }
}

/*
Задача 5
Напишите функцию sumIntOrDoubleValues,
которая принимает список элементов типа Any и
возвращает сумму всех целочисленных (Int) и
вещественных (Double) значений в списке.
Все остальные типы должны быть проигнорированы.
 */

fun sumIntOrDoubleValues(arg: List<Any>): Double {
    var result = 0.0
    for (i in arg) {
        when (i) {
            is Int -> result += i.toDouble()
            is Double -> result += i
        }
    }
    return result
}

/*
Задача 6
Создайте функцию tryCastToListAndPrint,
которая принимает параметр типа Any и пытается
привести его к типу List<*>. Если приведение успешно,
функция должна напечатать все строки из списка,
если элемент не является строкой то вывести
предупреждение об этом. Если приведение неудачно,
должно быть выведено сообщение об ошибке,
не прерывая выполнение программы.

 */

fun tryCastToListAndPrint(arg: Any) {
    when(arg){
        is List<*> -> for (i in arg){
            when(i){
                is String -> println(i)
                else -> println("Элемент $i не строка")
            }
        }
        else -> println("Ошибка, аргумент не может быть преобразован")
    }
    arg as? List<*> ?: "wefwefwefr"
}



fun main() {
    //Задание 1
//    analyzeDataType("lox")
//    analyzeDataType(5)
//    analyzeDataType(listOf(4,4,5,6))
//    analyzeDataType(mapOf(4 to "werew", 5 to 5))
//    analyzeDataType(false)
    //Задание 2
//    println( safeCastToList(4))
//    println( safeCastToList(listOf(4,5,5)))
    //Задание 3
//    println(getStringLengthOrZero(5))
//    println(getStringLengthOrZero("sdf"))
//    println(getStringLengthOrZero(null))
    //Задание 4
//    println(analyzeDataType2("123"))
//    println(analyzeDataType2(123))
//    println(analyzeDataType2(123.0))
//    println(analyzeDataType2(listOf(1)))
    //Задание 5
//    println(sumIntOrDoubleValues(listOf(1,1.0,"1",true)))
    //Задание 6
//      tryCastToListAndPrint(listOf(1,1.0,"1",true))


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

    val text: String? = null

    // Ошибка: NullPointerException

    try {
        val text2 = text!!.length
    } catch (e: NullPointerException){
        println("NullPointerException - не правильное приведение типов")
    }
    val array = arrayOf("w")
    try {
        array[1]
    } catch (e: ArrayIndexOutOfBoundsException){
        println("ArrayIndexOutOfBoundsException - не верно выбран индекс")
    }

    try {
        array[0].toInt()
    } catch (e: NumberFormatException){
        println("NumberFormatException - не верно приведён тип")
    }

    val isConnected = false

    try {
        // Выбрасываем исключение если состояние неверное
        check(isConnected)
    } catch (e: Throwable){
        println("IllegalStateException - не верное состояние")
    }

    try {
        val str = "String" as Int
    } catch (e: Throwable){
        println("ClassCastException")
    }

    try {
        val int = "er".toDouble()
    } catch (e: Throwable) {
        println("IllegalArgumentException")
    }

    try {
        val hugeArray = IntArray(Int.MAX_VALUE)
    } catch (e: OutOfMemoryError) {
        println("OutOfMemoryError - попытка выделить больше памяти, чем доступно")
    }

    fun infiniteRecursion() {
        infiniteRecursion() // Вызывает сама себя без условия выхода
    }

    try {
        infiniteRecursion()
    } catch (e: VirtualMachineError) {
        println("StackOverflowError - когда происходит зацикленный вызов каких либо действий")
    }
}