package com.calendartodo.app

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.*
import com.calendartodo.app.notifications.NotificationHelper
import com.calendartodo.app.workers.CleanupWorker
import com.calendartodo.app.workers.RescheduleWorker
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class CalendarTodoApp : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createChannels(this)
        schedulePeriodicReschedule()
        scheduleMonthlyCleanup()
    }

    private fun schedulePeriodicReschedule() {
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "reschedule_worker",
            ExistingPeriodicWorkPolicy.KEEP,
            RescheduleWorker.periodicWorkRequest()
        )
    }

    private fun scheduleMonthlyCleanup() {
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            CleanupWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            CleanupWorker.scheduleMonthly()
        )
    }
}
