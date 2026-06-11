package com.calendartodo.app.workers

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.calendartodo.app.data.repository.TaskRepository
import com.calendartodo.app.notifications.AlarmScheduler
import com.calendartodo.app.notifications.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

@HiltWorker
class RescheduleWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val taskRepository: TaskRepository,
    private val alarmScheduler: AlarmScheduler
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        taskRepository.rescheduleOverdueTasks()
        return Result.success()
    }

    companion object {
        fun periodicWorkRequest(): PeriodicWorkRequest =
            PeriodicWorkRequestBuilder<RescheduleWorker>(1, TimeUnit.HOURS)
                .setConstraints(Constraints.Builder().build())
                .build()
    }
}
