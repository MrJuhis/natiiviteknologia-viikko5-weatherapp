package com.example.kotlinperusteet.viewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinperusteet.BuildConfig
import com.example.kotlinperusteet.data.RetrofitInstance
import kotlinx.coroutines.launch

data class WeatherUiState(
    val city: String = "",
    val temperature: String = "",
    val feelsLike: String = "",
    val description: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class WeatherViewModel : ViewModel() {
    var uiState by mutableStateOf(WeatherUiState())
        private set

    fun updateCity(newCity: String) {
        uiState = uiState.copy(city = newCity)
    }

    fun fetchWeather() {
        if (uiState.city.isBlank()) {
            uiState = uiState.copy(error = "Invalid city name")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)

            try {
                val response = RetrofitInstance.weatherApi.getCurrentWeather(
                    city = uiState.city,
                    apiKey = BuildConfig.WEATHER_API
                )

                uiState = uiState.copy(
                    temperature = "${response.main.temp} °C",
                    feelsLike = "${response.main.feels_like} °C",
                    description = response.weather.firstOrNull()?.description ?: "",
                    isLoading = false
                )

            } catch (e: Exception) {
                uiState = uiState.copy(
                    error = "Error retrieving weather data",
                    isLoading = false
                )
            }
        }
    }
}
