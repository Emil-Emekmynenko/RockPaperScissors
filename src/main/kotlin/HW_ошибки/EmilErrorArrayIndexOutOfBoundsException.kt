package com.emil.HW_ошибки

class EmilErrorArrayIndexOutOfBoundsException(
    massage: String = "Произошла ошибка доступа к массиву",
    arg: ArrayIndexOutOfBoundsException
            ): RuntimeException(massage,arg) {
}