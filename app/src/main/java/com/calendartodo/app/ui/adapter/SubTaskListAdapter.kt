package com.calendartodo.app.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskStatus
import com.calendartodo.app.databinding.ItemSubtaskListBinding
import java.text.SimpleDateFormat
import java.util.*

class SubTaskListAdapter(
    private val onTaskClick: (Task) -> Unit
) : ListAdapter<Task, SubTaskListAdapter.VH>(DiffCallback()) {

    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(ItemSubtaskListBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    inner class VH(private val b: ItemSubtaskListBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(task: Task) {
            b.textTitle.text = task.title
            b.textTime.text = task.scheduledStartTime?.let { timeFormat.format(Date(it)) } ?: "Unscheduled"
            b.textDuration.text = "${task.estimatedMinutes}min"
            b.progressBar.progress = task.progressPercent
            val color = when (task.status) {
                TaskStatus.COMPLETED -> Color.parseColor("#4CAF50")
                TaskStatus.IN_PROGRESS -> Color.parseColor("#2196F3")
                TaskStatus.RESCHEDULED -> Color.parseColor("#FF9800")
                TaskStatus.PARTIAL -> Color.parseColor("#9C27B0")
                else -> Color.parseColor("#9E9E9E")
            }
            b.viewStatusDot.setBackgroundColor(color)
            b.root.setOnClickListener { onTaskClick(task) }
        }
    }

    private class DiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(old: Task, new: Task) = old.id == new.id
        override fun areContentsTheSame(old: Task, new: Task) = old == new
    }
}
