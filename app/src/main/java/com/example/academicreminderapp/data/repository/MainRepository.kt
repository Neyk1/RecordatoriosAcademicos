package com.example.academicreminderapp.data.repository

import com.example.academicreminderapp.data.local.TaskDao
import com.example.academicreminderapp.data.local.TaskEntity
import kotlinx.coroutines.flow.Flow

class MainRepository(private val taskDao: TaskDao) {

    val allTasks: Flow<List<TaskEntity>> = taskDao.getAllTasks()

    fun getTaskStream(id: Int): Flow<TaskEntity?> =
        taskDao.getTaskById(id)

    fun getTasksByDateRange(startOfDay: Long, endOfDay: Long): Flow<List<TaskEntity>> =
        taskDao.getTasksByDateRange(startOfDay, endOfDay)

    suspend fun insertTask(task: TaskEntity): Long =
        taskDao.insertTask(task)

    suspend fun deleteTask(task: TaskEntity) =
        taskDao.deleteTask(task)

    suspend fun updateTask(task: TaskEntity) =
        taskDao.updateTask(task)

    suspend fun deleteAllTasks() =
        taskDao.deleteAllTasks()
}