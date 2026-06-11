package com.calendartodo.app.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.calendartodo.app.R
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskStatus
import com.calendartodo.app.data.model.TimeSlot
import com.calendartodo.app.databinding.ItemSlotHeaderBinding
import com.calendartodo.app.databinding.ItemTaskCardBinding

private const val VIEW_TYPE_SLOT = 0
private const val VIEW_TYPE_TASK = 1
private const val VIEW_TYPE_EMPTY = 2

sealed class TimelineItem {
    data class SlotHeader(val slot: TimeSlot) : TimelineItem()
    data class TaskItem(val task: Task) : TimelineItem()
    data class EmptySlot(val slot: TimeSlot) : TimelineItem()
}

class DailyTimelineAdapter(
    private val onTaskClick: (Task) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val items = mutableListOf<TimelineItem>()

    fun submitData(slots: List<TimeSlot>, tasks: List<Task>) {
        items.clear()
        slots.forEach { slot ->
            items.add(TimelineItem.SlotHeader(slot))
            val slotTasks = tasks.filter { task ->
                val start = task.scheduledStartTime ?: return@filter false
                val end   = task.scheduledEndTime   ?: return@filter false
                val startCal = java.util.Calendar.getInstance().apply { timeInMillis = start }
                val endCal   = java.util.Calendar.getInstance().apply { timeInMillis = end }
                val taskStartHour = startCal.get(java.util.Calendar.HOUR_OF_DAY) +
                        startCal.get(java.util.Calendar.MINUTE) / 60.0
                val taskEndHour   = endCal.get(java.util.Calendar.HOUR_OF_DAY) +
                        endCal.get(java.util.Calendar.MINUTE) / 60.0
                // Show in slot if task overlaps the slot's time range
                taskStartHour < slot.endHour && taskEndHour > slot.startHour
            }
            if (slotTasks.isEmpty()) {
                items.add(TimelineItem.EmptySlot(slot))
            } else {
                slotTasks.forEach { items.add(TimelineItem.TaskItem(it)) }
            }
        }
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int) = when (items[position]) {
        is TimelineItem.SlotHeader -> VIEW_TYPE_SLOT
        is TimelineItem.TaskItem -> VIEW_TYPE_TASK
        is TimelineItem.EmptySlot -> VIEW_TYPE_EMPTY
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VIEW_TYPE_SLOT -> SlotHeaderVH(ItemSlotHeaderBinding.inflate(inflater, parent, false))
            VIEW_TYPE_TASK -> TaskCardVH(ItemTaskCardBinding.inflate(inflater, parent, false))
            else -> EmptySlotVH(inflater.inflate(R.layout.item_empty_slot, parent, false))
        }
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is TimelineItem.SlotHeader -> (holder as SlotHeaderVH).bind(item.slot)
            is TimelineItem.TaskItem -> (holder as TaskCardVH).bind(item.task, onTaskClick)
            is TimelineItem.EmptySlot -> { }
        }
    }

    inner class SlotHeaderVH(private val b: ItemSlotHeaderBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(slot: TimeSlot) {
            b.textSlotLabel.text = slot.label
        }
    }

    inner class TaskCardVH(private val b: ItemTaskCardBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(task: Task, onClick: (Task) -> Unit) {
            // Strikethrough and dim completed tasks
            b.textTaskTitle.text = task.title
            b.textTaskTitle.paintFlags = if (task.status == TaskStatus.COMPLETED) {
                b.textTaskTitle.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                b.textTaskTitle.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }
            b.textTaskTitle.alpha = if (task.status == TaskStatus.COMPLETED) 0.6f else 1.0f

            b.textTaskTime.text = if (task.scheduledStartTime != null && task.scheduledEndTime != null) {
                val startCal = java.util.Calendar.getInstance().apply { timeInMillis = task.scheduledStartTime }
                val endCal   = java.util.Calendar.getInstance().apply { timeInMillis = task.scheduledEndTime }
                String.format(
                    "%02d:%02d – %02d:%02d",
                    startCal.get(java.util.Calendar.HOUR_OF_DAY), startCal.get(java.util.Calendar.MINUTE),
                    endCal.get(java.util.Calendar.HOUR_OF_DAY),   endCal.get(java.util.Calendar.MINUTE)
                )
            } else "Unscheduled"
            b.textTaskDuration.text = "${task.estimatedMinutes}min"
            b.chipStatus.text = task.status.name
            b.chipPriority.text = task.priority.name
            b.progressTask.progress = task.progressPercent
            b.root.setOnClickListener { onClick(task) }

            val statusColor = when (task.status) {
                TaskStatus.COMPLETED -> Color.parseColor("#4CAF50")
                TaskStatus.IN_PROGRESS -> Color.parseColor("#2196F3")
                TaskStatus.RESCHEDULED -> Color.parseColor("#FF9800")
                TaskStatus.PARTIAL -> Color.parseColor("#9C27B0")
                TaskStatus.PENDING -> Color.parseColor("#9E9E9E")
            }
            b.viewStatusBar.setBackgroundColor(statusColor)
        }
    }

    inner class EmptySlotVH(view: View) : RecyclerView.ViewHolder(view)
}
