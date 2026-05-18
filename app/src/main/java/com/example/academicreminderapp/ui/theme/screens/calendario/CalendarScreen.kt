package com.example.academicreminderapp.ui.theme.screens.calendario

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.academicreminderapp.ui.theme.screens.home.TaskItem
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToSettings: () -> Unit,
    viewModel: CalendarViewModel
) {
    val calendarState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis()
    )

    val selectedDateMillis = calendarState.selectedDateMillis ?: System.currentTimeMillis()

    LaunchedEffect(selectedDateMillis) {
        viewModel.setDate(selectedDateMillis)
    }

    val tasks by viewModel.tasksByDate.collectAsState()

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToHome,
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Calendario") },
                    label = { Text("Calendario") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToSettings,
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Ajustes") },
                    label = { Text("Ajustes") }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8F9FA))
        ) {
            // HEADER con DatePicker
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF3F51B5)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    Text(
                        text = "Mi Calendario",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(16.dp)
                    )
                    
                    DatePicker(
                        state = calendarState,
                        showModeToggle = false,
                        title = null,
                        headline = null,
                        colors = DatePickerDefaults.colors(
                            containerColor = Color.Transparent,
                            titleContentColor = Color.White,
                            headlineContentColor = Color.White,
                            weekdayContentColor = Color.White.copy(alpha = 0.7f),
                            subheadContentColor = Color.White.copy(alpha = 0.7f),
                            navigationContentColor = Color.White,
                            yearContentColor = Color.White,
                            disabledYearContentColor = Color.White.copy(alpha = 0.3f),
                            selectedYearContentColor = Color(0xFF3F51B5),
                            selectedYearContainerColor = Color.White,
                            dayContentColor = Color.White,
                            disabledDayContentColor = Color.White.copy(alpha = 0.3f),
                            selectedDayContentColor = Color(0xFF3F51B5),
                            selectedDayContainerColor = Color.White,
                            todayContentColor = Color.White,
                            todayDateBorderColor = Color.White
                        )
                    )
                }
            }

            // LISTA DE TAREAS
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.List,
                        contentDescription = null,
                        tint = Color(0xFF3F51B5)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    @Suppress("UNUSED_VARIABLE")
                    val dummy = "" // Solo para mantener estructura si fuera necesario
                    Text(
                        text = "Tareas del día",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF3F51B5)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (tasks.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No hay tareas para este día", color = Color.Gray)
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(tasks) { task ->
                            val bgColor = when (task.priority) {
                                "Alta" -> Color(0xFFFFEBEE)
                                "Media" -> Color(0xFFFFF8E1)
                                else -> Color(0xFFE8F5E9)
                            }
                            val textColor = when (task.priority) {
                                "Alta" -> Color(0xFFC62828)
                                "Media" -> Color(0xFFF9A825)
                                else -> Color(0xFF2E7D32)
                            }
                            
                            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                            // Forzamos el formato a UTC para que coincida con la fecha guardada
                            sdf.timeZone = TimeZone.getTimeZone("UTC")
                            val dateStr = sdf.format(Date(task.dateMillis))

                            TaskItem(
                                title = task.title,
                                desc = task.desc,
                                date = dateStr,
                                priority = task.priority,
                                status = task.status,
                                bgColor = bgColor,
                                textColor = textColor,
                                onClick = { /* Navegar al detalle si es necesario */ }
                            )
                        }
                    }
                }
            }
        }
    }
}
