package com.calendartodo.app.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import com.calendartodo.app.data.db.TaskDao
import com.calendartodo.app.data.model.ApprovalStatus
import com.calendartodo.app.data.model.RecurrenceEngine
import com.calendartodo.app.data.model.RecurrenceType
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskStatus
import com.calendartodo.app.data.model.TimeSlotEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepository @Inject constructor(private val dao: TaskDao) {

    fun getAllTasks(): LiveData<List<Task>> = dao.getAllTasks()
    fun getParentTasks(): LiveData<List<Task>> = dao.getParentTasks()
    fun getPendingApprovalTasks(): LiveData<List<Task>> = dao.getTasksByApprovalStatus(ApprovalStatus.PENDING_APPROVAL)

    fun getTasksForDay(dateMs: Long): LiveData<List<Task>> {
        val (start, end) = getDayRange(dateMs)
        return dao.getTasksForDay(start, end)
    }

    fun getTasksForWeek(dateMs: Long): LiveData<List<Task>> {
        val cal = Calendar.getInstance().apply { timeInMillis = dateMs }
        cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.add(Calendar.WEEK_OF_YEAR, 1)
        return dao.getTasksForWeek(start, cal.timeInMillis)
    }

    fun getTasksForMonth(dateMs: Long): LiveData<List<Task>> {
        val cal = Calendar.getInstance().apply { timeInMillis = dateMs }
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.add(Calendar.MONTH, 1)
        return dao.getTasksForMonth(start, cal.timeInMillis)
    }

    // Flow variants for combining with preferences
    fun getTasksForDayFlow(dateMs: Long): Flow<List<Task>> {
        val (start, end) = getDayRange(dateMs)
        return dao.getTasksForDayFlow(start, end)
    }

    fun getTasksForWeekFlow(dateMs: Long): Flow<List<Task>> {
        val cal = Calendar.getInstance().apply { timeInMillis = dateMs }
        cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.add(Calendar.WEEK_OF_YEAR, 1)
        return dao.getTasksForWeekFlow(start, cal.timeInMillis)
    }

    fun getTasksForMonthFlow(dateMs: Long): Flow<List<Task>> {
        val cal = Calendar.getInstance().apply { timeInMillis = dateMs }
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.add(Calendar.MONTH, 1)
        return dao.getTasksForMonthFlow(start, cal.timeInMillis)
    }

    fun getSubTasksForTask(parentId: Long): LiveData<List<Task>> = dao.getSubTasksForTask(parentId)
    fun getRecurringInstances(parentId: Long): LiveData<List<Task>> = dao.getRecurringInstances(parentId)

    suspend fun getTaskById(id: Long): Task? = dao.getTaskById(id)

    fun getTaskByIdAsLiveData(id: Long): LiveData<Task?> = dao.getTaskByIdAsLiveData(id)

    suspend fun insertTask(task: Task): Long {
        val id = dao.insertTask(task)

        if (task.recurrenceType != RecurrenceType.NONE) {
            // For recurring tasks, first schedule the PARENT task to get its actual date
            // Then use that date as the base for generating instances
            val parentTaskWithId = task.copy(id = id)

            // If task is manually scheduled, use that date; otherwise auto-schedule it
            val scheduledParentTask = if (task.scheduledStartTime != null) {
                parentTaskWithId
            } else {
                // Auto-schedule the parent task first
                when (val result = scheduleTask(parentTaskWithId)) {
                    is ScheduleResult.Success -> result.task
                    is ScheduleResult.NoSlotFound -> parentTaskWithId // Keep unscheduled if no slot
                }
            }

            // Now generate instances using the PARENT's actual scheduled date as base
            val instances = RecurrenceEngine.generateInstances(scheduledParentTask, id)

            if (instances.isNotEmpty()) {
                val instanceIds = dao.insertTasks(instances)
                // Schedule each recurring instance on its specific target day
                instanceIds.zip(instances).forEach { (instanceId, instance) ->
                    val targetDayMs = instance.scheduledStartTime ?: return@forEach
                    val slot = findSlotOnSpecificDay(instance.copy(id = instanceId), targetDayMs)
                    if (slot != null) {
                        dao.rescheduleTask(instanceId, slot.first, slot.second)
                    } else {
                        // Clear the temporary scheduledStartTime if no slot found
                        dao.rescheduleTask(instanceId, 0L, 0L)
                    }
                }
            }

            // Update the parent task in DB with its schedule (if it got scheduled)
            if (scheduledParentTask.scheduledStartTime != null &&
                scheduledParentTask.scheduledStartTime != task.scheduledStartTime) {
                dao.rescheduleTask(
                    id,
                    scheduledParentTask.scheduledStartTime,
                    scheduledParentTask.scheduledEndTime!!
                )
            }
        }
        return id
    }

    suspend fun insertTasks(tasks: List<Task>): List<Long> = dao.insertTasks(tasks)

    suspend fun updateTask(task: Task) = dao.updateTask(task)

    suspend fun updateTaskStatus(id: Long, status: TaskStatus) = dao.updateTaskStatus(id, status)

    suspend fun updateTaskProgress(id: Long, progress: Int) = dao.updateTaskProgress(id, progress)

    suspend fun updateApprovalStatus(id: Long, status: ApprovalStatus) = dao.updateApprovalStatus(id, status)

    suspend fun deleteTask(task: Task) = dao.deleteTask(task)

    suspend fun scheduleTask(task: Task): ScheduleResult {
        val scheduled = findNextAvailableSlot(task)
        return if (scheduled != null) {
            val updated = task.copy(
                scheduledStartTime = scheduled.first,
                scheduledEndTime = scheduled.second
            )
            dao.updateTask(updated)
            ScheduleResult.Success(updated)
        } else {
            val suggestions = findAlternativeSlots(task)
            ScheduleResult.NoSlotFound(task, suggestions)
        }
    }

    suspend fun rescheduleOverdueTasks() {
        val now = System.currentTimeMillis()
        val overdue = dao.getOverdueTasks(now)
        overdue.forEach { task ->
            val slot = findNextAvailableSlot(task) ?: return@forEach
            dao.rescheduleTask(task.id, slot.first, slot.second)
            dao.updateTaskStatus(task.id, TaskStatus.RESCHEDULED)
        }
    }

    /**
     * Finds the earliest free start time within a slot for a task of [durationMs] milliseconds.
     * Tasks are packed sequentially: the new task starts immediately after the last occupied end.
     * Returns null if the task does not fit before [slotEndMs].
     */
    private suspend fun findFreeStartInSlot(
        slotStartMs: Long,
        slotEndMs: Long,
        durationMs: Long
    ): Long? {
        val occupied = dao.getScheduledTasksInRange(slotStartMs, slotEndMs)
        // Find the latest end time among tasks already in this slot
        val latestEnd = occupied
            .mapNotNull { it.scheduledEndTime }
            .maxOrNull()
            ?: slotStartMs
        val candidateStart = maxOf(latestEnd, slotStartMs)
        return if (candidateStart + durationMs <= slotEndMs) candidateStart else null
    }

    /**
     * Returns the epoch ms range (dayStart, dayEnd) covering all allowed slots on [dayStart].
     * Used for full-day-blocking tasks whose duration exceeds any single slot.
     */
    private fun getAllowedDayRange(dayStart: Long, task: Task): Pair<Long, Long>? {
        val slots = TimeSlotEngine.getSlotsForDay(dayStart)
        val allowed = slots.filter { task.allowedSlotTypes.contains(it.slotType) }
        if (allowed.isEmpty()) return null
        val first = TimeSlotEngine.getSlotStartEpoch(dayStart, allowed.first().startHour)
        val last  = TimeSlotEngine.getSlotStartEpoch(dayStart, allowed.last().endHour)
        return Pair(first, last)
    }

    private suspend fun findSlotOnSpecificDay(task: Task, targetDayMs: Long): Pair<Long, Long>? {
        val dayStart = getDayStart(targetDayMs)
        val cal = Calendar.getInstance().apply { timeInMillis = dayStart }
        val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)

        val dayAllowed = task.recurrenceType == RecurrenceType.WEEKLY ||
                task.recurrenceType == RecurrenceType.MONTHLY ||
                task.allowedDaysOfWeek.isEmpty() ||
                task.allowedDaysOfWeek.contains(dayOfWeek)

        if (!dayAllowed) return null

        val durationMs = task.estimatedMinutes * 60_000L
        val slots = TimeSlotEngine.getSlotsForDay(dayStart)

        // Try fitting inside individual slots first
        for (slot in slots) {
            if (!task.allowedSlotTypes.contains(slot.slotType)) continue
            if (slot.durationMinutes < task.estimatedMinutes) continue
            val slotStartMs = TimeSlotEngine.getSlotStartEpoch(dayStart, slot.startHour)
            val slotEndMs = TimeSlotEngine.getSlotStartEpoch(dayStart, slot.endHour)
            val freeStart = findFreeStartInSlot(slotStartMs, slotEndMs, durationMs)
            if (freeStart != null) return Pair(freeStart, freeStart + durationMs)
        }

        // Task is larger than any single slot — try scheduling it across the whole allowed day range
        val dayRange = getAllowedDayRange(dayStart, task) ?: return null
        val freeStart = findFreeStartInSlot(dayRange.first, dayRange.second, durationMs)
        if (freeStart != null) return Pair(freeStart, freeStart + durationMs)

        return null
    }

    private suspend fun findNextAvailableSlot(task: Task): Pair<Long, Long>? {
        val now = System.currentTimeMillis()
        val cal = Calendar.getInstance().apply { timeInMillis = now }
        val durationMs = task.estimatedMinutes * 60_000L
        var daysChecked = 0
        while (daysChecked < 30) {
            val dayStart = getDayStart(cal.timeInMillis)
            val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
            if (task.allowedDaysOfWeek.contains(dayOfWeek)) {
                val slots = TimeSlotEngine.getSlotsForDay(dayStart)

                // Try individual slots first
                for (slot in slots) {
                    if (!task.allowedSlotTypes.contains(slot.slotType)) continue
                    if (slot.durationMinutes < task.estimatedMinutes) continue
                    val slotStartMs = TimeSlotEngine.getSlotStartEpoch(dayStart, slot.startHour)
                    val slotEndMs = TimeSlotEngine.getSlotStartEpoch(dayStart, slot.endHour)
                    if (slotStartMs <= now && daysChecked == 0) continue
                    val freeStart = findFreeStartInSlot(slotStartMs, slotEndMs, durationMs)
                    if (freeStart != null) return Pair(freeStart, freeStart + durationMs)
                }

                // Task is larger than any single slot — try across the whole allowed day range
                val dayRange = getAllowedDayRange(dayStart, task)
                if (dayRange != null) {
                    if (dayRange.first <= now && daysChecked == 0) {
                        cal.add(Calendar.DAY_OF_MONTH, 1); daysChecked++; continue
                    }
                    val freeStart = findFreeStartInSlot(dayRange.first, dayRange.second, durationMs)
                    if (freeStart != null) return Pair(freeStart, freeStart + durationMs)
                }
            }
            cal.add(Calendar.DAY_OF_MONTH, 1)
            daysChecked++
        }
        return null
    }

    private fun getDayRange(dateMs: Long): Pair<Long, Long> {
        val start = getDayStart(dateMs)
        val cal = Calendar.getInstance().apply { timeInMillis = start }
        cal.add(Calendar.DAY_OF_MONTH, 1)
        return Pair(start, cal.timeInMillis)
    }

    private fun getDayStart(dateMs: Long): Long {
        val cal = Calendar.getInstance().apply {
            timeInMillis = dateMs
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return cal.timeInMillis
    }

    private suspend fun findAlternativeSlots(task: Task): List<SlotSuggestion> {
        val suggestions = mutableListOf<SlotSuggestion>()
        val now = System.currentTimeMillis()
        val cal = Calendar.getInstance().apply { timeInMillis = now }
        val durationMs = task.estimatedMinutes * 60_000L

        // Look for alternatives in the next 7 days
        repeat(7) { dayOffset ->
            val dayStart = getDayStart(cal.timeInMillis)
            val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)

            if (task.allowedDaysOfWeek.contains(dayOfWeek)) {
                val slots = TimeSlotEngine.getSlotsForDay(dayStart)
                for (slot in slots) {
                    if (!task.allowedSlotTypes.contains(slot.slotType)) continue
                    val slotStartMs = TimeSlotEngine.getSlotStartEpoch(dayStart, slot.startHour)
                    val slotEndMs = TimeSlotEngine.getSlotStartEpoch(dayStart, slot.endHour)
                    if (slotStartMs <= now && dayOffset == 0) continue

                    val occupied = dao.getScheduledTasksInRange(slotStartMs, slotEndMs)
                    val latestEnd = occupied.mapNotNull { it.scheduledEndTime }.maxOrNull() ?: slotStartMs
                    val freeStart = maxOf(latestEnd, slotStartMs)
                    val freeMinutes = ((slotEndMs - freeStart) / 60_000L).toInt()
                    val fits = freeStart + durationMs <= slotEndMs

                    val statusLabel = if (occupied.isEmpty()) "" else " (${freeMinutes}min free)"
                    suggestions.add(
                        SlotSuggestion(
                            date = dayStart,
                            slotType = slot.slotType,
                            slotLabel = "${slot.label}$statusLabel",
                            startTime = freeStart,
                            endTime = freeStart + durationMs,
                            fits = fits
                        )
                    )
                }
            }
            cal.add(Calendar.DAY_OF_MONTH, 1)
        }

        return suggestions
            .sortedByDescending { it.fits }
            .take(5)
    }

    suspend fun deleteOldCompletedTasks(monthsAgo: Int = 4) {
        val cal = Calendar.getInstance()
        cal.add(Calendar.MONTH, -monthsAgo)
        val cutoffTimestamp = cal.timeInMillis
        dao.deleteOldCompletedTasks(cutoffTimestamp)
    }
}

sealed class ScheduleResult {
    data class Success(val task: Task) : ScheduleResult()
    data class NoSlotFound(val task: Task, val suggestions: List<SlotSuggestion>) : ScheduleResult()
}

data class SlotSuggestion(
    val date: Long,
    val slotType: String,
    val slotLabel: String,
    val startTime: Long,
    val endTime: Long,
    val fits: Boolean = true
)
