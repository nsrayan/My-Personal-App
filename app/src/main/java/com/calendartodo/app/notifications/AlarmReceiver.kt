package com.calendartodo.app.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getLongExtra("taskId", -1L)
        val title = intent.getStringExtra("taskTitle") ?: "Task"
        val notifId = intent.getIntExtra("notifId", taskId.toInt())
        if (taskId != -1L) {
            NotificationHelper.showTaskReminder(context, taskId, title, notifId)
        }
    }
}
