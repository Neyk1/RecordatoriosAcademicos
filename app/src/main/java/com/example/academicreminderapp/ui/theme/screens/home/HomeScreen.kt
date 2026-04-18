package com.example.academicreminderapp.ui.theme.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

@Composable
fun HomeScreen(
    onNavigateToDetail: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Tareas Académicas") }) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Lista de tareas")

            Button(onClick = onNavigateToDetail) {
                Text("Agregar tarea")
            }
        }
    }
}