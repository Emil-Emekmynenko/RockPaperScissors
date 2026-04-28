package com.emil.HW_enum_class

enum class TypeOfHousing(val housingBase: String) {
    ECONOMY("Экономичный"),
    COMFORT("Комфорт"),
    BUSINESS("Бизнес"),
    PREMIUM("Премиум"),
    ELITE("Элитный");

    fun printTypeOfHousing(){
        val print: List<TypeOfHousing> = TypeOfHousing.entries.sortedBy {it.name.length}
        print.forEach{ println(it.housingBase)}
    }
}

fun main() {
    TypeOfHousing.PREMIUM.printTypeOfHousing()
}