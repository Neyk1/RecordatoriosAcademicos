package com.example.academicreminderapp.data.repository

import com.example.academicreminderapp.data.local.TaskDao
import com.example.academicreminderapp.data.local.TaskEntity
import kotlinx.coroutines.flow.Flow

class MainRepository(private val taskDao: TaskDao) {

    val allTasks: Flow<List<TaskEntity>> = taskDao.getAllTasks()

    fun getTaskStream(id: Int): Flow<TaskEntity?> =
        taskDao.getTaskById(id)

    suspend fun insertTask(task: TaskEntity) =
        taskDao.insert(task)

    suspend fun deleteTask(task: TaskEntity) =
        taskDao.delete(task)

    suspend fun updateTask(task: TaskEntity) =
        taskDao.update(task)
}