package com.example.academicreminderapp.ui.theme.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicreminderapp.data.local.TaskEntity
import com.example.academicreminderapp.data.repository.MainRepository
import kotlinx.coroutines.launch

class DetailViewModel(private val repository: MainRepository) : ViewModel() {

    fun updateTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }
}