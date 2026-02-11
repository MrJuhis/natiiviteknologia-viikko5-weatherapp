package com.example.kotlinperusteet.data

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("data/2.5/weather")
    suspend fun getCurrentWeather(
        @Query("appid") apiKey: String,
        @Query("q") city: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}