package com.emil.HW_enum_class

enum class Status {
    PASS,
    BROKEN,
    FAILURE,
}

fun status(arg: ()-> Unit): Status {
    return if (arg != Exception()) Status.PASS else if (arg == AssertionError()) Status.FAILURE else Status.BROKEN
}