package com.calendartodo.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.databinding.ItemApprovalBinding

class ApprovalAdapter(
    private val onApprove: (Task) -> Unit,
    private val onReject: (Task) -> Unit
) : ListAdapter<Task, ApprovalAdapter.ApprovalVH>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ApprovalVH {
        return ApprovalVH(ItemApprovalBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ApprovalVH, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ApprovalVH(private val b: ItemApprovalBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(task: Task) {
            b.textTitle.text = task.title
            b.textDescription.text = task.description.ifBlank { "No description" }
            b.textDetails.text = buildString {
                append("Est: ${task.estimatedMinutes}min  •  ${task.priority}  •  ${task.taskType}")
                if (task.geminiSuggested) append("  •  AI Suggested")
            }
            b.btnApprove.setOnClickListener { onApprove(task) }
            b.btnReject.setOnClickListener { onReject(task) }
        }
    }

    private class DiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(old: Task, new: Task) = old.id == new.id
        override fun areContentsTheSame(old: Task, new: Task) = old == new
    }
}
