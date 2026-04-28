package com.emil.Homework_class

/*
Природное явление: Луна Создайте объект Moon, который будет представлять Луну.
Добавьте свойства isVisible (Boolean), чтобы отображать, видна ли Луна в данный момент, и phase (String),
чтобы отображать текущую фазу Луны (например, "Full Moon", "New Moon"). Добавьте метод showPhase(),
 который выводит текущую фазу Луны.
 */

object Moon {
    var isVisible = true
    var phase = "Full Moon"

    fun showPhase() : String {
        return when{
            isVisible -> phase
            !isVisible -> "New Moon"
            else -> "Не знаю такую фазу"
        }
    }
}
