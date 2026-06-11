package com.calendartodo.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.calendartodo.app.data.remote.SubTaskSuggestion
import com.calendartodo.app.databinding.ItemSubtaskApprovalBinding

class SubTaskApprovalAdapter(
    private val suggestions: MutableList<SubTaskSuggestion>
) : RecyclerView.Adapter<SubTaskApprovalAdapter.VH>() {

    private val selected = mutableSetOf<Int>().apply { addAll(suggestions.indices) }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(ItemSubtaskApprovalBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount() = suggestions.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(suggestions[position], position)
    }

    fun getApprovedSuggestions(): List<SubTaskSuggestion> {
        return selected.map { suggestions[it] }
    }

    inner class VH(private val b: ItemSubtaskApprovalBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(suggestion: SubTaskSuggestion, position: Int) {
            b.checkboxSelect.isChecked = selected.contains(position)
            b.textTitle.text = suggestion.title
            b.textDescription.text = suggestion.description
            b.textDetails.text = "${suggestion.estimatedMinutes}min  •  ${suggestion.priority}  •  ${suggestion.taskType}"
            b.checkboxSelect.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) selected.add(position) else selected.remove(position)
            }
        }
    }
}
