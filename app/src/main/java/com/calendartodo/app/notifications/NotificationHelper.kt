package com.calendartodo.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.calendartodo.app.R
import com.calendartodo.app.ui.MainActivity

object NotificationHelper {
    const val CHANNEL_REMINDERS = "channel_reminders"
    const val CHANNEL_RESCHEDULE = "channel_reschedule"
    const val CHANNEL_APPROVAL = "channel_approval"

    fun createChannels(context: Context) {
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_REMINDERS, "Task Reminders", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Reminders for upcoming tasks"
            }
        )
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_RESCHEDULE, "Rescheduled Tasks", NotificationManager.IMPORTANCE_DEFAULT).apply {
                description = "Notifications when tasks are auto-rescheduled"
            }
        )
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_APPROVAL, "Approval Needed", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Subtasks and attributes awaiting your approval"
            }
        )
    }

    fun showTaskReminder(context: Context, taskId: Long, title: String, notifId: Int) {
        val intent = Intent(context, MainActivity::class.java).apply {
            putExtra("taskId", taskId)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pi = PendingIntent.getActivity(context, notifId, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val notif = NotificationCompat.Builder(context, CHANNEL_REMINDERS)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Task Starting Soon")
            .setContentText(title)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pi)
            .build()
        NotificationManagerCompat.from(context).notify(notifId, notif)
    }

    fun showRescheduleNotification(context: Context, title: String, newTime: String, notifId: Int) {
        val intent = Intent(context, MainActivity::class.java)
        val pi = PendingIntent.getActivity(context, notifId, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val notif = NotificationCompat.Builder(context, CHANNEL_RESCHEDULE)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Task Rescheduled")
            .setContentText("\"$title\" moved to $newTime")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pi)
            .build()
        NotificationManagerCompat.from(context).notify(notifId, notif)
    }

    fun showApprovalNotification(context: Context, taskTitle: String, notifId: Int) {
        val intent = Intent(context, MainActivity::class.java).apply {
            putExtra("openApproval", true)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pi = PendingIntent.getActivity(context, notifId, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val notif = NotificationCompat.Builder(context, CHANNEL_APPROVAL)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Subtasks Need Approval")
            .setContentText("New subtasks for \"$taskTitle\" are ready for review")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pi)
            .build()
        NotificationManagerCompat.from(context).notify(notifId, notif)
    }
}
