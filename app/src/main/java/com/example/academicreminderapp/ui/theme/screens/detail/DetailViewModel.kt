package com.example.academicreminderapp.ui.theme.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicreminderapp.data.local.TaskEntity
import com.example.academicreminderapp.data.repository.MainRepository
import com.example.academicreminderapp.util.TaskScheduler
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repository: MainRepository,
    private val scheduler: TaskScheduler
) : ViewModel() {

    fun getTask(id: Int): Flow<TaskEntity?> {
        return repository.getTaskStream(id)
    }

    fun deleteTask(task: TaskEntity, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.deleteTask(task)
            scheduler.cancelTaskReminder(task.id)
            onSuccess()
        }
    }

    fun updateTask(task: TaskEntity, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.updateTask(task)
            // Si la fecha cambió, deberíamos re-programar.
            // Por simplicidad, lo re-programamos siempre que se actualice.
            scheduler.scheduleTaskReminder(task)
            onSuccess()
        }
    }
}