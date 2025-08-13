package com.example.weatherapp

import kotlinx.coroutines.*

fun main() {
    runBlocking {
        println("Weather forecast")
        delay(5000)
        println("Sunny")
    }
}
