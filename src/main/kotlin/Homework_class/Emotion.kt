package com.emil.Homework_class
/*
Аспект реальности: Эмоция Создайте класс Emotion, который представляет эмоцию.
У него должно быть свойство type (String) и intensity (Int).
Добавьте метод express(), который выводит описание эмоции в зависимости от её типа и интенсивности.
 */
class Emotion(
    val type: String,
    val intensity: Int
) {
    fun express(): String {
        return when{
            type == "Радость" && intensity in 8..10 -> "Всё хорошо"
            type == "Спокойствие" && intensity in 5..7 -> "Могло быть и лучше"
            type == "Грусть" && intensity in 0..4 -> "Обратитесь к психологу"
            else -> "По другим случаям обратитесь за консультацией"

        }
    }
}