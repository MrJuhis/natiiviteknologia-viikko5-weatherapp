package com.example.kotlinperusteet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlinperusteet.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val viewModel: WeatherViewModel = viewModel()

            NavHost(navController = navController, startDestination = "Home") {
                composable("Home") {
                    Home(
                        taskViewModel = viewModel,
                        onTaskClick = { id ->
                            //
                        },
                        onAddClick = {
                            //
                        }
                    )
                }
            }
        }
    }
}