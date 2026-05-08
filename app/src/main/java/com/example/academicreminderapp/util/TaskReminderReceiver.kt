package com.example.academicreminderapp.util

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class TaskReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val title = intent.getStringExtra("taskTitle") ?: "Recordatorio de Tarea"
        val desc = intent.getStringExtra("taskDesc") ?: ""
        val taskId = intent.getIntExtra("taskId", 0)

        val notificationHelper = NotificationHelper(context)
        notificationHelper.showNotification(title, desc, taskId)
    }
}