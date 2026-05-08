package com.example.academicreminderapp.ui.theme.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicreminderapp.data.local.TaskEntity
import com.example.academicreminderapp.data.repository.MainRepository
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: MainRepository
) : ViewModel() {

    // Lista de tareas obtenidas del repositorio
    val tasks = repository.allTasks

    // Agregar nueva tarea
    fun addTask(task: TaskEntity) {

        viewModelScope.launch {

            repository.insertTask(task)
        }
    }

    // Eliminar tarea
    fun deleteTask(task: TaskEntity) {

        viewModelScope.launch {

            repository.deleteTask(task)
        }
    }
}