package com.example.academicreminderapp.ui.theme.screens.calendario

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicreminderapp.data.local.TaskEntity
import com.example.academicreminderapp.data.repository.MainRepository
import kotlinx.coroutines.flow.*
import java.util.Calendar
import java.util.TimeZone

class CalendarViewModel(private val repository: MainRepository) : ViewModel() {

    private val _selectedDate = MutableStateFlow(System.currentTimeMillis())
    val selectedDate: StateFlow<Long> = _selectedDate

    val tasksByDate: StateFlow<List<TaskEntity>> = _selectedDate
        .flatMapLatest { dateMillis ->
            // Usamos UTC para calcular el inicio y fin del día
            val calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
            calendar.timeInMillis = dateMillis
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            calendar.set(Calendar.MILLISECOND, 0)
            val startOfDay = calendar.timeInMillis
            
            calendar.set(Calendar.HOUR_OF_DAY, 23)
            calendar.set(Calendar.MINUTE, 59)
            calendar.set(Calendar.SECOND, 59)
            calendar.set(Calendar.MILLISECOND, 999)
            val endOfDay = calendar.timeInMillis
            
            repository.getTasksByDateRange(startOfDay, endOfDay)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setDate(dateMillis: Long?) {
        if (dateMillis != null) {
            _selectedDate.value = dateMillis
        }
    }
}
