package com.example.activity4_mobdev

import android.R.attr.name
fun greetUser(name: String): String {
    return "Hello and welcome, $name!"
}

fun main() {
    val name = "Naomi Kysha Magbutay"
    var age = 20
    age += 1

    println("My name is $name and I am $age years old")

    val greeting = greetUser("Naomi")
    println(greeting)
}



