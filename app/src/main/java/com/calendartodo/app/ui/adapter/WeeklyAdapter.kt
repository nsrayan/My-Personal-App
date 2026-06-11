package com.calendartodo.app.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskStatus
import com.calendartodo.app.databinding.ItemWeekDayBinding
import java.text.SimpleDateFormat
import java.util.*

data class WeekDay(
    val dateMs: Long,
    val dayLabel: String,
    val tasks: List<Task>
)

class WeeklyAdapter(
    private val onTaskClick: (Task) -> Unit
) : RecyclerView.Adapter<WeeklyAdapter.WeekDayVH>() {

    private val days = mutableListOf<WeekDay>()
    private val dayFormat = SimpleDateFormat("EEE\ndd", Locale.getDefault())

    // Slot time windows: (startHour, endHour) for slots 1-6
    private val SLOT_WINDOWS = listOf(
        Pair(7, 9),
        Pair(10, 12),
        Pair(13, 15),
        Pair(16, 18),
        Pair(19, 21),
        Pair(22, 24)
    )

    private fun getSlotNumberForTime(timeMs: Long): Int {
        val cal = Calendar.getInstance().apply { timeInMillis = timeMs }
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        return SLOT_WINDOWS.indexOfFirst { (start, end) -> hour >= start && hour < end } + 1
    }

    fun submitData(tasks: List<Task>, weekStart: Long) {
        days.clear()
        for (i in 0..6) {
            val dayMs = weekStart + i * 86_400_000L
            val cal = Calendar.getInstance().apply { timeInMillis = dayMs }
            val (start, end) = Pair(
                dayMs.also { cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0) },
                dayMs + 86_400_000L
            )
            val dayTasks = tasks.filter { task ->
                task.scheduledStartTime?.let { it in start until end } ?: false
            }
            days.add(WeekDay(dayMs, dayFormat.format(Date(dayMs)), dayTasks))
        }
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeekDayVH {
        return WeekDayVH(ItemWeekDayBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount() = days.size

    override fun onBindViewHolder(holder: WeekDayVH, position: Int) {
        holder.bind(days[position], onTaskClick)
    }

    inner class WeekDayVH(private val b: ItemWeekDayBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(day: WeekDay, onTaskClick: (Task) -> Unit) {
            b.textDayLabel.text = day.dayLabel
            val today = Calendar.getInstance()
            val dayCal = Calendar.getInstance().apply { timeInMillis = day.dateMs }
            val isToday = today.get(Calendar.DAY_OF_YEAR) == dayCal.get(Calendar.DAY_OF_YEAR) &&
                    today.get(Calendar.YEAR) == dayCal.get(Calendar.YEAR)
            b.textDayLabel.setBackgroundColor(if (isToday) Color.parseColor("#E3F2FD") else Color.TRANSPARENT)

            b.containerTasks.removeAllViews()
            day.tasks.forEach { task ->
                val slotNum = task.scheduledStartTime?.let { getSlotNumberForTime(it) } ?: 0
                val slotPrefix = if (slotNum > 0) "S$slotNum: " else ""
                val chip = com.google.android.material.chip.Chip(b.root.context).apply {
                    text = "$slotPrefix${task.title}"
                    isClickable = true
                    chipBackgroundColor = android.content.res.ColorStateList.valueOf(
                        when (task.status) {
                            TaskStatus.COMPLETED -> Color.parseColor("#C8E6C9")
                            TaskStatus.IN_PROGRESS -> Color.parseColor("#BBDEFB")
                            TaskStatus.RESCHEDULED -> Color.parseColor("#FFE0B2")
                            else -> Color.parseColor("#F5F5F5")
                        }
                    )
                    setOnClickListener { onTaskClick(task) }
                }
                b.containerTasks.addView(chip)
            }

            if (day.tasks.isEmpty()) {
                val emptyView = android.widget.TextView(b.root.context).apply {
                    text = "Free"
                    setTextColor(Color.parseColor("#BDBDBD"))
                    textSize = 11f
                }
                b.containerTasks.addView(emptyView)
            }
        }
    }
}
