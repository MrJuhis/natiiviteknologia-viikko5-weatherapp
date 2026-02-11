package com.example.kotlinperusteet.data

data class WeatherResponse(
    val name: String,
    val main: main,
    val weather: List<weather>
)

data class main(
    val temp: Double,
    val feels_like: Double
)

data class weather(
    val description: String
)