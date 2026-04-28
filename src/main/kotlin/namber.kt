package com.emil

fun nbDig(n:Int, d:Int): Int{
    val listNumber = mutableListOf<Int>()
    var i = 0
    while (i <= n ) {
        val k = i * i
        listNumber.add(k)
        i++
    }
    val charNumber = listNumber.toString().split("")

    return charNumber.count { it == d.toString()}
}

/*
Введение
Идёт война, о которой никто не знает — война алфавитов!
Есть две группы враждующих букв. Напряжение между буквами левого и правого полушария было слишком велико, и началась война.

Задача
Напишите функцию, которая принимает fightстроку, состоящую только из строчных букв, и возвращает победителя. Если побеждает левая сторона, возвращайте Left side wins!, если побеждает правая сторона, возвращайте Right side wins!, в противном случае возвращайте Let's fight again!.

Буквы левой стороны и их сила:

 w - 4
 p - 3
 b - 2
 s - 1
Буквы правой стороны и их сила:

 m - 4
 q - 3
 d - 2
 z - 1
Остальные буквы не имеют силы и являются лишь жертвами. Сложите значения силы букв каждой стороны, чтобы определить, кто победит.

Пример
AlphabetWar("z");        //=> Right side wins!
AlphabetWar("zdqmwpbs"); //=> Let's fight again!
AlphabetWar("zzzzs");    //=> Right side wins!
AlphabetWar("wwwwwwz");  //=> Left side wins!
 */

fun alphabetWar(fight: String): String {
    //val leftHalf1 = fight.split("").map { it.contains() }
    val fightSplit = fight.split("")
    var leftCount = 0
    var rightCount = 0
    for (i in fightSplit) {
        leftCount = when (i) {
            'w'.toString() -> leftCount + 4
            'p'.toString() -> leftCount + 3
            'b'.toString() -> leftCount + 2
            's'.toString() -> leftCount + 1
            else -> leftCount + 0
        }
    }
    for (i in fightSplit) {
        rightCount = when (i) {
            'm'.toString() -> rightCount + 4
            'q'.toString() -> rightCount + 3
            'd'.toString() -> rightCount + 2
            'z'.toString() -> rightCount + 1
            else -> rightCount + 0
        }
    }
    return if(leftCount > rightCount){
        "Left side wins!"
    } else if (leftCount < rightCount){
        "Right side wins!"
    } else "Let's fight again!"
}

fun makeComplement(dna : String) = dna
    .map {
        when (it) {
            'A' -> 'T'
            'T' -> 'A'
            'C' -> 'G'
            else -> 'C'
        }
    }.joinToString("")

fun londonCityHackerв(journey: Array<Any>): String {
    val countString = journey.count { it == it.toString()} * 2.40
    for (i in 0 until journey.size - 1) {
        if (journey[i]::class == journey[i + 1]::class) {
            println("Совпадение: элементы ${journey[i]} и ${journey[i + 1]} — оба типа ${journey[i]::class.simpleName}")
        }
    }
    val countInt = journey.count { it != it.toString()} / 2 * 1.50
    return "£${countString + countInt}0"
}
fun londonCityHacker(route: Array<Any>): String {
    var total = 0.0
    var i = 0

    while (i < route.size) {
        if (route[i] is String) {
            // метро
            total += 2.40
            i++
        } else {
            // блок подряд идущих автобусов
            var busCount = 0
            while (i < route.size && route[i] is Int) {
                busCount++
                i++
            }
            // каждые два автобуса считаются как один проезд
            total += ((busCount + 1) / 2) * 1.50
        }
    }

    return "£" + String.format("%.2f", total)
}

fun countChildren(children: Int): String {
    return when {
        children == 3 -> "Норм"
        children > 3 -> "в шоке"
        else -> "расстроены"
    }
}

fun printMap(map: Map<String,Int>){

    for(entries in map){
        println("key:${entries.key} = value${entries.value}")
    }
    println(map.values)
    println(map.keys)
    val mapFruits = mapOf("apple" to 3.99, "pineapple" to 5.99)
    val new1 = mapFruits.getOrElse("apple"){throw Exception("Not apple")}
    val new2 = mapFruits.containsKey("apple")
    val new3 = mapFruits.containsValue( 10.00)

    val listMap = mapFruits.map { "${it.key} = ${it.value}"}
}

fun doOperation(x: Int, y: Int, op:(Int, Int) -> Int){
    val result = op(x, y)
    println(result)
}

fun main() {
//    println( nbDig(5750,0))
//    println(alphabetWar("wpbs"))
//    println(makeComplement("AAAA"))
//    println(londonCityHacker(arrayOf(12, "Central", "Circle", 21)))
//    val a = readlnOrNull()
//    val length = a?.length ?: 0
//    println("$a")
//    println("$a")
//    println(countChildren(3))
//    val array = arrayOf(1,3,4,5,56,6)
//    val list = listOf(1,2,3)
//    val str = "dfsdfsdf"
//    for (i in array){
//        println(i)
//    }
//    for (i in list){
//        println(i)
//    }
//    for(i in str) {
//        println(i)
//    }
//    for (i in listOf(1,3,4).indices){
//        println(i)
//    }
//    val a: IntArray = intArrayOf(1,2,3,4)
//
//    val mutableMap = mutableMapOf(
//        "Москва" to "Россия",
//        "Берлин" to "Германия",
//        "Париж" to "Франция"
//    )
//    for ((key, value) in mutableMap){
//        println("$key -> $value")
//    }
//
//    val list1 = listOf(1,2,3)
//    val list2 = listOf(4,5,6)
//    val list3 = list1 + list2
//    println(list3.joinToString(" "))
//    println(mutableMap.entries)
//    println(mutableMap.keys)
//    println(mutableMap.values)
//
//    val map: Map<String,Int> = mapOf()
//    for((key,value) in map){
//        println("key:$key value$value}")
//    }
//
//    val sum = {a : Int, b: Int -> a + b}
//    val result = sum(2,2)
//    println(result)
//
//    val num: (a: Int) -> Int = {it + 1}
//    val num2 = num(5)
//    println(num2)
//
//    val num3: (Int) -> Boolean = {it == 5}
//    val num4 = num3(5)
//    println(num4)
//
//    val num5: (Int, Int) -> Int = { x, y -> x * y }
//    println(num5(7,8))
    doOperation(9,5, fun(x, y) = x + y)
    val sum = {a: Int, b: Int -> a + b}
    println(sum(3,4))

    withAllure { println("Hello") }
    val d = "u"
    withAllure{println(d)}

    val fun2 = fun(str: String): Int {
        return 1
    }
    val fun3 = {it: String -> 1}
    val fun4: (String)-> Int = {1}

    val fan5 = fun String.(a:Int, b:Int): Boolean{
        return a != b
    }

    val fun6: String.(Int,Int) -> Boolean = {a, b ->
        a != b
    }


}
fun withAllure(block:()->Unit){
    block()
}

fun num2(str: String): Int {
    return 1
}

fun String.num3(a:Int, b:Int): Boolean{
    return a != b
}
