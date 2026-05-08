package com.example.academicreminderapp.ui.theme.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicreminderapp.data.repository.MainRepository
import kotlinx.coroutines.launch

class SettingsViewModel(private val repository: MainRepository) : ViewModel() {

    fun clearAllTasks() {
        viewModelScope.launch {
            repository.deleteAllTasks()
        }
    }
}