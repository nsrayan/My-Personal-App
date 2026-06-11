package com.calendartodo.app.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.databinding.ItemMonthDayBinding
import java.util.*

data class MonthDay(
    val dateMs: Long?,
    val dayNumber: Int,
    val tasks: List<Task>,
    val isToday: Boolean,
    val isCurrentMonth: Boolean
)

class MonthlyAdapter(
    private val onDayClick: (Long) -> Unit,
    private val onTaskClick: (Task) -> Unit
) : RecyclerView.Adapter<MonthlyAdapter.MonthDayVH>() {

    private val days = mutableListOf<MonthDay?>()

    fun submitData(tasks: List<Task>, selectedDateMs: Long) {
        days.clear()
        val cal = Calendar.getInstance().apply { 
            timeInMillis = selectedDateMs
            firstDayOfWeek = Calendar.SUNDAY
        }
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH)

        cal.set(Calendar.DAY_OF_MONTH, 1)
        val firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - cal.firstDayOfWeek
        val firstOffset = if (firstDayOfWeek < 0) firstDayOfWeek + 7 else firstDayOfWeek
        val daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        val today = Calendar.getInstance()

        repeat(firstOffset) { days.add(null) }

        for (day in 1..daysInMonth) {
            val dayCal = Calendar.getInstance().apply {
                set(Calendar.YEAR, year)
                set(Calendar.MONTH, month)
                set(Calendar.DAY_OF_MONTH, day)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val dayStart = dayCal.timeInMillis
            val dayEnd = dayStart + 86_400_000L
            val dayTasks = tasks.filter { task ->
                task.scheduledStartTime?.let { it in dayStart until dayEnd } ?: false
            }
            val isToday = today.get(Calendar.YEAR) == year &&
                    today.get(Calendar.MONTH) == month &&
                    today.get(Calendar.DAY_OF_MONTH) == day
            days.add(MonthDay(dayStart, day, dayTasks, isToday, true))
        }
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonthDayVH {
        return MonthDayVH(ItemMonthDayBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount() = days.size

    override fun onBindViewHolder(holder: MonthDayVH, position: Int) {
        holder.bind(days[position])
    }

    inner class MonthDayVH(private val b: ItemMonthDayBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(day: MonthDay?) {
            if (day == null) {
                b.textDay.text = ""
                b.root.setBackgroundColor(Color.TRANSPARENT)
                b.dotContainer.removeAllViews()
                return
            }
            b.textDay.text = day.dayNumber.toString()
            b.root.setBackgroundColor(
                when {
                    day.isToday -> Color.parseColor("#E3F2FD")
                    else -> Color.WHITE
                }
            )
            b.dotContainer.removeAllViews()
            day.tasks.take(3).forEach { _ ->
                val dot = android.view.View(b.root.context).apply {
                    layoutParams = ViewGroup.LayoutParams(8, 8)
                    setBackgroundResource(com.calendartodo.app.R.drawable.circle_dot)
                }
                b.dotContainer.addView(dot)
            }
            day.dateMs?.let { ms ->
                b.root.setOnClickListener { onDayClick(ms) }
            }
        }
    }
}
