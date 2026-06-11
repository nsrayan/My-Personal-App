package com.calendartodo.app.data.model

data class TimeSlot(
    val windowIndex: Int,
    val startHour: Int,
    val endHour: Int,
    val isPersonal: Boolean,
    val date: Long,
    val label: String
) {
    val slotType: String get() = if (isPersonal) "PERSONAL" else "SLOT${windowIndex + 1}"
    val durationMinutes: Int get() = (endHour - startHour) * 60
}

object TimeSlotEngine {
    private val WINDOWS = listOf(
        Triple(6, 7, 9),
        Triple(9, 10, 12),
        Triple(12, 13, 15),
        Triple(15, 16, 18),
        Triple(18, 19, 21),
        Triple(21, 22, 24)
    )

    fun getSlotsForDay(dateEpochMs: Long): List<TimeSlot> {
        val slots = mutableListOf<TimeSlot>()
        WINDOWS.forEachIndexed { idx, (_, personalStart, windowEnd) ->
            slots.add(
                TimeSlot(
                    windowIndex = idx,
                    startHour = personalStart,
                    endHour = windowEnd,
                    isPersonal = false,
                    date = dateEpochMs,
                    label = "Slot ${idx + 1}"
                )
            )
        }
        return slots
    }

    fun getWindowLabel(windowIndex: Int): String {
        return "Slot ${windowIndex + 1}"
    }

    private fun formatHour(hour: Int): String {
        return when {
            hour == 0 || hour == 24 -> "12am"
            hour < 12 -> "${hour}am"
            hour == 12 -> "12pm"
            else -> "${hour - 12}pm"
        }
    }

    fun getSlotStartEpoch(dateEpochMs: Long, startHour: Int): Long {
        val cal = java.util.Calendar.getInstance().apply {
            timeInMillis = dateEpochMs
            set(java.util.Calendar.HOUR_OF_DAY, if (startHour == 24) 0 else startHour)
            set(java.util.Calendar.MINUTE, 0)
            set(java.util.Calendar.SECOND, 0)
            set(java.util.Calendar.MILLISECOND, 0)
            if (startHour == 24) add(java.util.Calendar.DAY_OF_MONTH, 1)
        }
        return cal.timeInMillis
    }
}
