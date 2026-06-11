package com.calendartodo.app.data.model

import java.util.Calendar

object RecurrenceEngine {

    fun generateInstances(template: Task, parentId: Long): List<Task> {
        if (template.recurrenceType == RecurrenceType.NONE) return emptyList()

        // Normalize endDate to end-of-day so instances on the last day are included
        val endDate = (template.recurrenceEndDate ?: run {
            Calendar.getInstance().apply { add(Calendar.YEAR, 1) }.timeInMillis
        }).let { endMs ->
            Calendar.getInstance().apply {
                timeInMillis = endMs
                set(Calendar.HOUR_OF_DAY, 23)
                set(Calendar.MINUTE, 59)
                set(Calendar.SECOND, 59)
                set(Calendar.MILLISECOND, 999)
            }.timeInMillis
        }

        // Use task's scheduledStartTime as base date if set, otherwise use today
        // This allows users to create recurring tasks starting from a future date
        val baseDate = template.scheduledStartTime?.let { startTime ->
            Calendar.getInstance().apply {
                timeInMillis = startTime
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis
        } ?: Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        return when (template.recurrenceType) {
            RecurrenceType.WEEKLY -> generateWeeklyInstances(template, parentId, endDate, baseDate)
            RecurrenceType.DAILY, RecurrenceType.CUSTOM -> generateDailyInstances(template, parentId, endDate, baseDate)
            RecurrenceType.MONTHLY -> generateMonthlyInstances(template, parentId, endDate, baseDate)
            RecurrenceType.NONE -> emptyList()
        }
    }

    private fun generateDailyInstances(template: Task, parentId: Long, endDate: Long, todayStart: Long): List<Task> {
        val instances = mutableListOf<Task>()
        var index = 1

        // First instance: today (if it's an allowed day)
        val todayCal = Calendar.getInstance().apply { timeInMillis = todayStart }
        val todayDayOfWeek = todayCal.get(Calendar.DAY_OF_WEEK)
        val isTodayAllowed = template.allowedDaysOfWeek.isEmpty() ||
                template.allowedDaysOfWeek.contains(todayDayOfWeek)
        if (isTodayAllowed && todayStart <= endDate) {
            instances.add(makeInstance(template, parentId, todayStart, index))
            index++
        }

        // Subsequent instances: following days
        var currentDate = todayStart
        var nextDate = nextOccurrence(currentDate, template.recurrenceType, template.recurrenceInterval)

        while (nextDate <= endDate) {
            val cal = Calendar.getInstance().apply { timeInMillis = nextDate }
            val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
            val isAllowedDay = template.allowedDaysOfWeek.isEmpty() ||
                    template.allowedDaysOfWeek.contains(dayOfWeek)
            if (isAllowedDay) {
                instances.add(makeInstance(template, parentId, nextDate, index))
                index++
            }
            currentDate = nextDate
            nextDate = nextOccurrence(currentDate, template.recurrenceType, template.recurrenceInterval)
        }
        return instances
    }

    private fun generateWeeklyInstances(template: Task, parentId: Long, endDate: Long, todayStart: Long): List<Task> {
        val instances = mutableListOf<Task>()
        var index = 1
        val allowedDays = template.allowedDaysOfWeek.sorted() // e.g. [3=Tue, 6=Fri]

        // Find the Sunday of the current week
        val weekCal = Calendar.getInstance().apply {
            timeInMillis = todayStart
        }
        while (weekCal.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY) {
            weekCal.add(Calendar.DAY_OF_MONTH, -1)
        }

        // Advance by interval weeks at a time, generating all allowed days within each week
        var weekOffset = 0
        while (true) {
            val weekStart = weekCal.timeInMillis + (weekOffset * 7L * 24 * 60 * 60 * 1000)
            if (weekStart > endDate) break

            val daysToCheck = if (allowedDays.isEmpty()) listOf(1,2,3,4,5,6,7) else allowedDays
            for (dayOfWeek in daysToCheck) {
                val dayCal = Calendar.getInstance().apply {
                    timeInMillis = weekStart
                    val currentDay = get(Calendar.DAY_OF_WEEK)
                    add(Calendar.DAY_OF_MONTH, dayOfWeek - currentDay)
                }
                val targetMs = dayCal.timeInMillis
                // Skip today/past and beyond end date
                if (targetMs <= todayStart || targetMs > endDate) continue
                instances.add(makeInstance(template, parentId, targetMs, index))
                index++
            }
            weekOffset += template.recurrenceInterval
        }
        return instances
    }

    private fun generateMonthlyInstances(template: Task, parentId: Long, endDate: Long, todayStart: Long): List<Task> {
        val instances = mutableListOf<Task>()
        var index = 1

        // First instance: current month (today's date)
        if (todayStart <= endDate) {
            instances.add(makeInstance(template, parentId, todayStart, index))
            index++
        }

        // Subsequent instances: next months
        var currentDate = todayStart
        var nextDate = nextOccurrence(currentDate, RecurrenceType.MONTHLY, template.recurrenceInterval)

        while (nextDate <= endDate) {
            instances.add(makeInstance(template, parentId, nextDate, index))
            index++
            currentDate = nextDate
            nextDate = nextOccurrence(currentDate, RecurrenceType.MONTHLY, template.recurrenceInterval)
        }
        return instances
    }

    private fun makeInstance(template: Task, parentId: Long, targetDate: Long, index: Int): Task {
        return template.copy(
            id = 0,
            status = TaskStatus.PENDING,
            progressPercent = 0,
            completedAt = null,
            scheduledStartTime = targetDate,
            scheduledEndTime = null,
            recurrenceParentId = parentId,
            recurrenceIndex = index,
            createdAt = System.currentTimeMillis()
        )
    }

    private fun nextOccurrence(fromMs: Long, type: RecurrenceType, interval: Int): Long {
        val cal = Calendar.getInstance().apply { timeInMillis = fromMs }
        when (type) {
            RecurrenceType.DAILY -> cal.add(Calendar.DAY_OF_YEAR, interval)
            RecurrenceType.WEEKLY -> cal.add(Calendar.WEEK_OF_YEAR, interval)
            RecurrenceType.MONTHLY -> cal.add(Calendar.MONTH, interval)
            RecurrenceType.CUSTOM -> cal.add(Calendar.DAY_OF_YEAR, interval)
            RecurrenceType.NONE -> { }
        }
        return cal.timeInMillis
    }

    fun describeRecurrence(task: Task): String {
        if (task.recurrenceType == RecurrenceType.NONE) return "One-time"
        val intervalStr = when {
            task.recurrenceInterval == 1 -> when (task.recurrenceType) {
                RecurrenceType.DAILY -> "Every day"
                RecurrenceType.WEEKLY -> "Every week"
                RecurrenceType.MONTHLY -> "Every month"
                RecurrenceType.CUSTOM -> "Every ${task.recurrenceInterval} days"
                RecurrenceType.NONE -> "One-time"
            }
            else -> when (task.recurrenceType) {
                RecurrenceType.DAILY -> "Every ${task.recurrenceInterval} days"
                RecurrenceType.WEEKLY -> "Every ${task.recurrenceInterval} weeks"
                RecurrenceType.MONTHLY -> "Every ${task.recurrenceInterval} months"
                RecurrenceType.CUSTOM -> "Every ${task.recurrenceInterval} days"
                RecurrenceType.NONE -> "One-time"
            }
        }
        return task.recurrenceEndDate?.let {
            val cal = Calendar.getInstance().apply { timeInMillis = it }
            "$intervalStr until ${cal.get(Calendar.DAY_OF_MONTH)}/${cal.get(Calendar.MONTH) + 1}/${cal.get(Calendar.YEAR)}"
        } ?: "$intervalStr (no end date)"
    }
}
