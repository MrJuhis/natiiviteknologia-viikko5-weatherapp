package com.example.kotlinperusteet

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlinperusteet.viewmodel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(
    taskViewModel: WeatherViewModel,
    onTaskClick: (Int) -> Unit = {},
    onAddClick: () -> Unit = {},
) {

    val state = taskViewModel.uiState

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                ),
                title = { Text("Weather App", color = Color.White) }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            TextField(
                value = state.city,
                onValueChange = { taskViewModel.updateCity(it) },
                label = { Text("City") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { taskViewModel.fetchWeather() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Search")
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (state.isLoading) {
                CircularProgressIndicator()
            }

            if (state.temperature.isNotEmpty()) {
                Text("Temperature: ${state.temperature}", color = Color.White)
                Text("Feels like: ${state.feelsLike}", color = Color.White)
                Text("Description: ${state.description}", color = Color.White)
            }

            state.error?.let {
                Spacer(modifier = Modifier.height(16.dp))
                Text(it, color = Color.Red)
            }
        }
    }
}
