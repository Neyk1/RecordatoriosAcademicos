package com.example.academicreminderapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.academicreminderapp.ui.theme.AcademicReminderAppTheme
import com.example.academicreminderapp.ui.theme.screens.home.HomeScreen
import com.example.academicreminderapp.ui.theme.screens.agregarRecordatorio.AddTaskScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AcademicReminderAppTheme {
                // 1. Creamos el controlador de navegación
                val navController = rememberNavController()

                // 2. Definimos el NavHost (el mapa de rutas)
                NavHost(
                    navController = navController,
                    startDestination = "home" // Pantalla de inicio
                ) {
                    // Ruta para la Home
                    composable("home") {
                        HomeScreen(
                            onNavigateToDetail = {
                                // Al pulsar el botón, vamos a la ruta "agregar"
                                navController.navigate("agregar")
                            }
                        )
                    }

                    // Ruta para Agregar Tarea
                    composable("agregar") {
                        AddTaskScreen(
                            onBack = {
                                // Al pulsar atrás, regresamos a la anterior
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}