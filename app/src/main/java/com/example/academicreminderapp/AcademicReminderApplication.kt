package com.example.academicreminderapp

import android.app.Application
import com.example.academicreminderapp.data.local.AppDatabase
import com.example.academicreminderapp.data.repository.MainRepository
import com.example.academicreminderapp.util.TaskScheduler

class AcademicReminderApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { MainRepository(database.taskDao()) }
    val scheduler by lazy { TaskScheduler(this) }
}