package com.calendartodo.app.workers

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.calendartodo.app.data.repository.TaskRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.util.Calendar
import java.util.concurrent.TimeUnit

@HiltWorker
class CleanupWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val taskRepository: TaskRepository
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        // Delete completed tasks older than 4 months
        taskRepository.deleteOldCompletedTasks(4)
        return Result.success()
    }

    companion object {
        const val WORK_NAME = "monthly_cleanup_worker"

        /**
         * Creates a work request that runs monthly on the 1st day of each month.
         * Calculates the initial delay to the next 1st of month at midnight.
         */
        fun scheduleMonthly(): PeriodicWorkRequest {
            val now = Calendar.getInstance()
            val nextRun = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
                set(Calendar.DAY_OF_MONTH, 1)
                add(Calendar.MONTH, 1) // Move to 1st of next month
            }

            val initialDelay = nextRun.timeInMillis - now.timeInMillis

            return PeriodicWorkRequestBuilder<CleanupWorker>(
                30, TimeUnit.DAYS // Approximately monthly
            )
                .setInitialDelay(initialDelay, TimeUnit.MILLISECONDS)
                .setConstraints(
                    Constraints.Builder()
                        .setRequiresBatteryNotLow(true)
                        .build()
                )
                .build()
        }
    }
}
