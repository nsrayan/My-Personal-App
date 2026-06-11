package com.calendartodo.app.ui.task

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.calendartodo.app.R
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskStatus
import com.calendartodo.app.data.remote.SubTaskSuggestion
import com.calendartodo.app.databinding.ActivityTaskDetailBinding
import com.calendartodo.app.ui.adapter.SubTaskListAdapter
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class TaskDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTaskDetailBinding
    private val viewModel: TaskViewModel by viewModels()
    private var taskId = -1L
    private var currentTask: Task? = null
    private val dateFormat = SimpleDateFormat("EEE, MMM dd  HH:mm", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        taskId = intent.getLongExtra("taskId", -1L)
        if (taskId == -1L) { finish(); return }

        setupSubTaskList()
        loadTask()
        setupButtons()
    }

    private fun loadTask() {
        viewModel.allTasks.observe(this) { tasks ->
            tasks.find { it.id == taskId }?.let { task ->
                currentTask = task
                bindTask(task)
            }
        }
    }

    private fun bindTask(task: Task) {
        title = if (task.isSubTask) "Subtask Detail" else "Task Detail"
        binding.textTitle.text = task.title
        binding.textDescription.text = task.description.ifBlank { "No description" }
        binding.textStatus.text = "Status: ${task.status.name}"
        binding.textPriority.text = "Priority: ${task.priority.name}"
        binding.textType.text = "Type: ${task.taskType.name}"
        binding.textEstimated.text = "Estimated: ${task.estimatedMinutes} min"
        binding.textScheduled.text = task.scheduledStartTime?.let { timeMs ->
            "Scheduled: ${dateFormat.format(Date(timeMs))}"
        } ?: "Scheduled: Not yet placed"
        binding.progressTask.progress = task.progressPercent
        binding.textProgress.text = "Progress: ${task.progressPercent}%"
        binding.chipGemini.visibility = if (task.geminiSuggested) View.VISIBLE else View.GONE

        if (!task.isSubTask) {
            viewModel.getSubTasksForTask(task.id).observe(this) { subtasks ->
                (binding.recyclerSubtasks.adapter as? SubTaskListAdapter)?.submitList(subtasks)
                binding.textSubtaskHeader.visibility = if (subtasks.isEmpty()) View.GONE else View.VISIBLE
            }
        } else {
            binding.cardSubtasks.visibility = View.GONE
        }
    }

    private fun setupSubTaskList() {
        val adapter = SubTaskListAdapter { task ->
            startActivity(Intent(this, TaskDetailActivity::class.java).apply {
                putExtra("taskId", task.id)
            })
        }
        binding.recyclerSubtasks.layoutManager = LinearLayoutManager(this)
        binding.recyclerSubtasks.adapter = adapter
    }

    private fun setupButtons() {
        binding.btnMarkComplete.setOnClickListener {
            currentTask?.let { task ->
                viewModel.updateTaskStatus(task.id, TaskStatus.COMPLETED)
                viewModel.updateProgress(task.id, 100)
                Toast.makeText(this, "Task marked complete", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnMarkInProgress.setOnClickListener {
            currentTask?.let { task ->
                viewModel.updateTaskStatus(task.id, TaskStatus.IN_PROGRESS)
            }
        }

        binding.btnUpdateProgress.setOnClickListener {
            showProgressDialog()
        }

        binding.btnGenerateSubtasks.setOnClickListener {
            currentTask?.let { task ->
                viewModel.generateSubTasksForTask(task)
            }
        }

        viewModel.subTaskSuggestions.observe(this) { state ->
            when (state) {
                is UiState.Loading -> binding.progressBar.visibility = View.VISIBLE
                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    showSubTaskApprovalFromDetail(state.data)
                }
                is UiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_LONG).show()
                }
                else -> binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun showProgressDialog() {
        val options = arrayOf("25%", "50%", "75%", "100%")
        AlertDialog.Builder(this)
            .setTitle("Update Progress")
            .setItems(options) { _, which ->
                val progress = (which + 1) * 25
                currentTask?.let { task ->
                    viewModel.updateProgress(task.id, progress)
                    if (progress == 100) viewModel.updateTaskStatus(task.id, TaskStatus.COMPLETED)
                    else if (progress > 0) viewModel.updateTaskStatus(task.id, TaskStatus.PARTIAL)
                }
            }
            .show()
    }

    private fun showSubTaskApprovalFromDetail(suggestions: List<com.calendartodo.app.data.remote.SubTaskSuggestion>) {
        AlertDialog.Builder(this)
            .setTitle("${suggestions.size} Subtasks Generated")
            .setMessage(suggestions.joinToString("\n") { "• ${it.title} (${it.estimatedMinutes}min)" })
            .setPositiveButton("Approve All") { _, _ ->
                currentTask?.let { task ->
                    viewModel.approveSubTasks(task, suggestions)
                }
                viewModel.resetSubTaskState()
            }
            .setNegativeButton("Cancel") { _, _ -> viewModel.resetSubTaskState() }
            .show()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_task_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> { finish(); true }
            R.id.action_edit -> {
                currentTask?.let { task ->
                    startActivity(Intent(this, AddTaskActivity::class.java).apply {
                        putExtra("taskId", task.id)
                        putExtra("isEdit", true)
                    })
                }
                true
            }
            R.id.action_delete -> {
                currentTask?.let { task ->
                    AlertDialog.Builder(this)
                        .setTitle("Delete Task")
                        .setMessage("Delete \"${task.title}\"?")
                        .setPositiveButton("Delete") { _, _ ->
                            viewModel.deleteTask(task)
                            finish()
                        }
                        .setNegativeButton("Cancel", null)
                        .show()
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
