package com.emil.HW_enum_class
enum class Planets(val aE: Double, val weightTonn: Double) {
    MERCURY(0.387, 3.3 * 1e20),
    VENUS(0.723, 4.9 * 1e21),
    EARTH(1.000, 6.0 * 1e21),
    MARS(1.524, 6.4 * 1e20),
    JUPITER(5.204, 1.9 * 1e24),
    SATURN(9.582, 5.7 * 1e23),
    URANUS(19.18, 8.7 * 1e22),
    NEPTUNE(30.1, 1.0 * 1e23),

}

fun filterPlanet(filter: (Planets) -> Boolean): Planets {
    val result: Planets = Planets.entries.firstOrNull(filter) ?: throw NoSuchElementException("Планета по заданному условию не найдена")
    return result
}

fun main() {
 val r = listOf("Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune").map { it.uppercase() }
    for (i in r){
        println(i)
    }

    println(filterPlanet { it.weightTonn < 1.9 * 1e24})
}