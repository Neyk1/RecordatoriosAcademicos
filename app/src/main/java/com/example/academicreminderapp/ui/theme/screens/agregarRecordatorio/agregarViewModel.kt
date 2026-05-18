package com.example.academicreminderapp.ui.theme.screens.agregarRecordatorio

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicreminderapp.data.local.TaskEntity
import com.example.academicreminderapp.data.repository.MainRepository
import com.example.academicreminderapp.util.TaskScheduler
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class AgregarViewModel(
    private val repository: MainRepository,
    private val scheduler: TaskScheduler
) : ViewModel() {
    var title by mutableStateOf("")
    var description by mutableStateOf("")
    var dueDate by mutableStateOf("")
    var priority by mutableStateOf("Media")

    fun isFormValid() = title.isNotBlank() && dueDate.isNotBlank()

    fun saveTask(onSuccess: () -> Unit) {
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        // Forzamos el parseo en UTC para evitar desfases locales
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        val date = sdf.parse(dueDate)
        val millis = date?.time ?: System.currentTimeMillis()

        val task = TaskEntity(
            title = title,
            desc = description,
            dateMillis = millis,
            priority = priority,
            status = "Pendiente"
        )

        viewModelScope.launch {
            val id = repository.insertTask(task)
            val savedTask = task.copy(id = id.toInt())
            scheduler.scheduleTaskReminder(savedTask)
            onSuccess()
        }
    }
}
