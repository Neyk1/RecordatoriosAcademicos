package com.example.academicreminderapp.ui.theme.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.academicreminderapp.data.repository.MainRepository
import com.example.academicreminderapp.ui.theme.screens.agregarRecordatorio.AgregarViewModel
import com.example.academicreminderapp.ui.theme.screens.calendario.CalendarViewModel
import com.example.academicreminderapp.ui.theme.screens.detail.DetailViewModel
import com.example.academicreminderapp.ui.theme.screens.home.HomeViewModel
import com.example.academicreminderapp.ui.theme.screens.settings.SettingsViewModel
import com.example.academicreminderapp.util.TaskScheduler

class ViewModelFactory(
    private val repository: MainRepository,
    private val scheduler: TaskScheduler
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(repository) as T
            modelClass.isAssignableFrom(CalendarViewModel::class.java) -> CalendarViewModel(repository) as T
            modelClass.isAssignableFrom(AgregarViewModel::class.java) -> AgregarViewModel(repository, scheduler) as T
            modelClass.isAssignableFrom(DetailViewModel::class.java) -> DetailViewModel(repository, scheduler) as T
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> SettingsViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}