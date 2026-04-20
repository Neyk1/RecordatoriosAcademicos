package com.example.academicreminderapp.ui.theme.screens.agregarRecordatorio

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Definimos un estado simple para la tarea
data class TaskUiState(
    val title: String = "",
    val description: String = "",
    val dueDate: String = "",
    val priority: String = "Media"
)

class AgregarViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    // Funciones para actualizar el estado desde la UI
    fun updateTitle(newTitle: String) {
        _uiState.update { it.copy(title = newTitle) }
    }

    fun updateDescription(newDescription: String) {
        _uiState.update { it.copy(description = newDescription) }
    }

    fun updateDueDate(newDate: String) {
        _uiState.update { it.copy(dueDate = newDate) }
    }

    fun updatePriority(newPriority: String) {
        _uiState.update { it.copy(priority = newPriority) }
    }

    fun saveTask() {
        val currentState = _uiState.value
        // Aquí llamarías a tu Repositorio o Base de Datos
        println("Guardando tarea: ${currentState.title}, ${currentState.dueDate}")
    }
}