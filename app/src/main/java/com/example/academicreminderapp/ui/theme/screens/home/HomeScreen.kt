package com.example.academicreminderapp.ui.theme.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.academicreminderapp.data.local.TaskEntity
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onNavigateToAgregar: () -> Unit,
    onNavigateToDetail: (Int) -> Unit,
    onNavigateToCalendar: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val tasks by viewModel.tasks.collectAsState(initial = emptyList())
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Todas") }

    val filteredTasks = tasks.filter {
        val matchesSearch = it.title.contains(searchQuery, ignoreCase = true) || 
                          it.desc.contains(searchQuery, ignoreCase = true)
        val matchesFilter = when (selectedFilter) {
            "Todas" -> true
            "Pendientes" -> it.status == "Pendiente"
            "En progreso" -> it.status == "En progreso"
            "Completadas" -> it.status == "Completada"
            "Alta" -> it.priority == "Alta"
            else -> true
        }
        matchesSearch && matchesFilter
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAgregar,
                containerColor = Color(0xFF3F51B5),
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToCalendar,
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
            HeaderSection(tasks)

            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Buscar tareas...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(Modifier.height(12.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("Todas", "Pendientes", "En progreso", "Completadas", "Alta")) { filter ->
                        FilterChip(
                            selected = selectedFilter == filter,
                            onClick = { selectedFilter = filter },
                            label = { Text(filter) }
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredTasks) { task ->
                    val priorityColors = when (task.priority) {
                        "Alta" -> Color(0xFFFFEBEE) to Color(0xFFC62828)
                        "Media" -> Color(0xFFFFF8E1) to Color(0xFFF9A825)
                        else -> Color(0xFFE8F5E9) to Color(0xFF2E7D32)
                    }
                    
                    val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    // Forzamos el formato a UTC para evitar desfases de un día
                    sdf.timeZone = TimeZone.getTimeZone("UTC")
                    val dateStr = sdf.format(Date(task.dateMillis))

                    TaskItem(
                        title = task.title,
                        desc = task.desc,
                        date = dateStr,
                        priority = task.priority,
                        status = task.status,
                        bgColor = priorityColors.first,
                        textColor = priorityColors.second,
                        onClick = { onNavigateToDetail(task.id) }
                    )
                }
                
                if (filteredTasks.isEmpty()) {
                    item {
                        Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text("No hay tareas que mostrar", color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeaderSection(tasks: List<TaskEntity>) {
    val pending = tasks.count { it.status == "Pendiente" }
    val inProgress = tasks.count { it.status == "En progreso" }
    val completed = tasks.count { it.status == "Completada" }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFF3F51B5),
                RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .padding(24.dp)
    ) {
        Text(
            text = "Academic Reminder",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatCard(pending.toString(), "Pendientes")
            StatCard(inProgress.toString(), "En curso")
            StatCard(completed.toString(), "Hechas")
        }
    }
}

@Composable
fun StatCard(number: String, label: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = number, color = Color.White, fontWeight = FontWeight.Bold)
            Text(text = label, color = Color.White, fontSize = 11.sp)
        }
    }
}

@Composable
fun TaskItem(
    title: String,
    desc: String,
    date: String,
    priority: String,
    status: String,
    bgColor: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Surface(color = bgColor, shape = RoundedCornerShape(8.dp)) {
                    Text(
                        text = priority,
                        color = textColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(text = desc, color = Color.Gray, fontSize = 13.sp, maxLines = 1)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.DateRange,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier.size(16.dp)
                )
                Text(text = " $date", color = Color.Gray, fontSize = 12.sp)
                Spacer(Modifier.weight(1f))
                
                val statusColor = when(status) {
                    "Completada" -> Color(0xFF2E7D32)
                    "En progreso" -> Color(0xFFF9A825)
                    else -> Color.Gray
                }
                Text(
                    text = status,
                    color = statusColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
