package com.calendartodo.app.ui.approval

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.calendartodo.app.data.model.ApprovalStatus
import com.calendartodo.app.databinding.ActivityApprovalBinding
import com.calendartodo.app.ui.adapter.ApprovalAdapter
import com.calendartodo.app.ui.task.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ApprovalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityApprovalBinding
    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityApprovalBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = "Pending Approvals"

        val adapter = ApprovalAdapter(
            onApprove = { task -> viewModel.approveTask(task.id) },
            onReject = { task -> viewModel.rejectTask(task.id) }
        )
        binding.recyclerApproval.layoutManager = LinearLayoutManager(this)
        binding.recyclerApproval.adapter = adapter

        viewModel.pendingApprovalTasks.observe(this) { tasks ->
            adapter.submitList(tasks)
            binding.textEmpty.visibility = if (tasks.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
