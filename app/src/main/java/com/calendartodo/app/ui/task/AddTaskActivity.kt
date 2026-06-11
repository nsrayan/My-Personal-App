package com.calendartodo.app.ui.task

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.calendartodo.app.data.model.Priority
import com.calendartodo.app.data.model.RecurrenceType
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskStatus
import com.calendartodo.app.data.model.TaskType
import com.calendartodo.app.data.remote.SubTaskSuggestion
import com.calendartodo.app.databinding.ActivityAddTaskBinding
import com.calendartodo.app.databinding.DialogSubtaskApprovalBinding
import com.calendartodo.app.ui.adapter.SubTaskApprovalAdapter
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class AddTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTaskBinding
    private val viewModel: TaskViewModel by viewModels()
    private var currentTask: Task? = null
    private var isEditMode = false
    private var selectedRecurrenceEndDate: Long? = null
    private var selectedDeadlineDate: Long? = null
    private var selectedManualScheduleDate: Long? = null
    private var selectedManualStartHour: Int = 10
    private var selectedManualStartMinute: Int = 0
    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        // Check if in edit mode
        isEditMode = intent.getBooleanExtra("isEdit", false)
        val taskId = intent.getLongExtra("taskId", -1L)

        title = if (isEditMode) "Edit Task" else "Add New Task"

        setupSpinners()
        setupChips()
        setupRecurrence()
        setupObservers()

        // Set default deadline to 1 month from now for new tasks
        if (!isEditMode) {
            val defaultDeadline = Calendar.getInstance().apply { add(Calendar.MONTH, 1) }
            selectedDeadlineDate = defaultDeadline.timeInMillis
            binding.editDeadline.setText(dateFormat.format(defaultDeadline.time))
        }

        // Setup deadline date picker
        binding.editDeadline.setOnClickListener {
            val cal = Calendar.getInstance()
            selectedDeadlineDate?.let { cal.timeInMillis = it }
            DatePickerDialog(this, { _, year, month, day ->
                cal.set(year, month, day, 23, 59, 59)
                selectedDeadlineDate = cal.timeInMillis
                binding.editDeadline.setText(dateFormat.format(cal.time))
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        // Setup auto-schedule switch
        setupAutoSchedule()

        // Load task data if editing
        if (isEditMode && taskId != -1L) {
            loadTaskForEditing(taskId)
        }

        binding.btnSuggestAttributes.setOnClickListener {
            val title = binding.editTitle.text.toString().trim()
            if (title.isEmpty()) { Toast.makeText(this, "Enter task title first", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
            val tempTask = buildTaskFromForm()
            viewModel.suggestAttributesForTask(tempTask)
        }

        binding.btnSave.setOnClickListener {
            val title = binding.editTitle.text.toString().trim()
            if (title.isEmpty()) { Toast.makeText(this, "Enter task title", Toast.LENGTH_SHORT).show(); return@setOnClickListener }

            if (isEditMode && currentTask != null) {
                // Update existing task
                val baseTask = buildTaskFromForm().copy(
                    id = currentTask!!.id,
                    createdAt = currentTask!!.createdAt
                )
                val updatedTask = if (!binding.switchAutoSchedule.isChecked) {
                    // Manual: apply the chosen date + time
                    createManualScheduledTask(baseTask)
                } else {
                    // Auto: clear existing schedule so TaskViewModel reschedules it
                    baseTask.copy(scheduledStartTime = null, scheduledEndTime = null)
                }
                viewModel.updateTask(updatedTask)
            } else {
                // Add new task
                val task = buildTaskFromForm()
                
                // Handle manual scheduling if auto-schedule is OFF
                val manualScheduledTask = if (!binding.switchAutoSchedule.isChecked) {
                    createManualScheduledTask(task)
                } else null
                
                viewModel.addTask(manualScheduledTask ?: task, binding.switchGenerateSubtasks.isChecked)
            }
        }
    }

    private fun loadTaskForEditing(taskId: Long) {
        viewModel.getTaskById(taskId).observe(this) { task: Task? ->
            task?.let { taskData ->
                currentTask = taskData
                binding.editTitle.setText(taskData.title)
                binding.editDescription.setText(taskData.description)
                binding.editEstimatedMinutes.setText(taskData.estimatedMinutes.toString())
                // Priority spinner removed - using default

                // Set deadline
                taskData.deadline?.let { deadlineMs ->
                    selectedDeadlineDate = deadlineMs
                    binding.editDeadline.setText(dateFormat.format(Date(deadlineMs)))
                }

                // Set recurrence
                val recurrencePos = when (taskData.recurrenceType) {
                    RecurrenceType.DAILY -> 1
                    RecurrenceType.WEEKLY -> 2
                    RecurrenceType.MONTHLY -> 3
                    RecurrenceType.CUSTOM -> 4
                    else -> 0
                }
                binding.spinnerRecurrence.setSelection(recurrencePos)
                binding.editRecurrenceInterval.setText(taskData.recurrenceInterval.toString())
                taskData.recurrenceEndDate?.let { endDateMs ->
                    selectedRecurrenceEndDate = endDateMs
                    // Could add UI to show end date
                }

                // Set day chips
                val dayChips = listOf(
                    binding.chipSun to 1, binding.chipMon to 2, binding.chipTue to 3,
                    binding.chipWed to 4, binding.chipThu to 5, binding.chipFri to 6, binding.chipSat to 7
                )
                dayChips.forEach { (chip, dayNum) ->
                    chip.isChecked = taskData.allowedDaysOfWeek.contains(dayNum)
                }

                // Set slot chips
                val slotChips = listOf(
                    binding.chipSlot1 to 1, binding.chipSlot2 to 2, binding.chipSlot3 to 3,
                    binding.chipSlot4 to 4, binding.chipSlot5 to 5, binding.chipSlot6 to 6
                )
                slotChips.forEach { (chip, slotNum) ->
                    chip.isChecked = taskData.allowedSlotTypes.contains("SLOT$slotNum")
                }

                // Handle auto-schedule switch based on task's current schedule
                val isManuallyScheduled = taskData.scheduledStartTime != null && taskData.scheduledEndTime != null
                binding.switchAutoSchedule.isChecked = !isManuallyScheduled
                binding.layoutManualSchedule.visibility = if (isManuallyScheduled) View.VISIBLE else View.GONE

                // If manually scheduled, populate manual fields
                if (isManuallyScheduled) {
                    taskData.scheduledStartTime?.let { startTimeMs ->
                        selectedManualScheduleDate = startTimeMs
                        binding.editScheduleDate.setText(dateFormat.format(Date(startTimeMs)))

                        val cal = Calendar.getInstance().apply { timeInMillis = startTimeMs }
                        selectedManualStartHour = cal.get(Calendar.HOUR_OF_DAY)
                        selectedManualStartMinute = cal.get(Calendar.MINUTE)
                        updateStartTimeDisplay()
                    }
                }

                // Hide AI generation switch when editing
                binding.switchGenerateSubtasks.visibility = View.GONE
            }
        }
    }

    private fun setupSpinners() {
        // Priority spinner removed
    }

    private fun setupRecurrence() {
        val recurrenceLabels = listOf("Does not repeat", "Daily", "Weekly", "Monthly", "Custom interval")
        binding.spinnerRecurrence.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, recurrenceLabels)

        binding.spinnerRecurrence.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {}
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val isRecurring = position > 0
                binding.layoutRecurrenceInterval.visibility = if (position == 4) View.VISIBLE else View.GONE
                binding.layoutRecurrenceEnd.visibility = if (isRecurring) View.VISIBLE else View.GONE
                binding.textRecurrenceSummary.visibility = if (isRecurring) View.VISIBLE else View.GONE
                val unit = when (position) {
                    1 -> " days"; 2 -> " weeks"; 3 -> " months"; 4 -> " days"; else -> ""
                }
                binding.textIntervalUnit.text = unit
                updateRecurrenceSummary()
            }
        }

        binding.btnPickEndDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                cal.set(year, month, day, 23, 59, 59)
                selectedRecurrenceEndDate = cal.timeInMillis
                binding.btnPickEndDate.text = dateFormat.format(cal.time)
                updateRecurrenceSummary()
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }
    }

    private fun updateRecurrenceSummary() {
        val pos = binding.spinnerRecurrence.selectedItemPosition
        if (pos == 0) return
        val type = when (pos) { 1 -> "day(s)"; 2 -> "week(s)"; 3 -> "month(s)"; else -> "day(s)" }
        val interval = binding.editRecurrenceInterval.text.toString().toIntOrNull() ?: 1
        val endStr = selectedRecurrenceEndDate?.let { "until ${dateFormat.format(Date(it))}" } ?: "no end date"
        binding.textRecurrenceSummary.text = "Repeats every $interval $type, $endStr"
    }

    private fun setupChips() {
        val dayChips = listOf(
            binding.chipSun to 1, binding.chipMon to 2, binding.chipTue to 3,
            binding.chipWed to 4, binding.chipThu to 5, binding.chipFri to 6, binding.chipSat to 7
        )
        dayChips.forEach { (chip, _) -> chip.isChecked = chip.id != binding.chipSun.id && chip.id != binding.chipSat.id }
        
        // Set default slot selection for new tasks (slots 2,3,4,5)
        if (!isEditMode) {
            binding.chipSlot1.isChecked = false
            binding.chipSlot2.isChecked = true
            binding.chipSlot3.isChecked = true
            binding.chipSlot4.isChecked = true
            binding.chipSlot5.isChecked = true
            binding.chipSlot6.isChecked = false
        }
    }

    private fun setupAutoSchedule() {
        // Set default manual schedule date to today
        if (!isEditMode) {
            val today = Calendar.getInstance()
            selectedManualScheduleDate = today.timeInMillis
            binding.editScheduleDate.setText(dateFormat.format(today.time))
        }

        // Setup manual schedule date picker
        binding.editScheduleDate.setOnClickListener {
            val cal = Calendar.getInstance()
            selectedManualScheduleDate?.let { cal.timeInMillis = it }
            DatePickerDialog(this, { _, year, month, day ->
                cal.set(year, month, day, 0, 0, 0)
                selectedManualScheduleDate = cal.timeInMillis
                binding.editScheduleDate.setText(dateFormat.format(cal.time))
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        // Setup exact start time picker
        updateStartTimeDisplay()
        binding.editStartTime.setOnClickListener {
            android.app.TimePickerDialog(this, { _, hour, minute ->
                selectedManualStartHour = hour
                selectedManualStartMinute = minute
                updateStartTimeDisplay()
            }, selectedManualStartHour, selectedManualStartMinute, true).show()
        }

        // Setup auto-schedule switch listener
        binding.switchAutoSchedule.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Auto-schedule ON - hide manual UI, show allowed days/slots
                binding.layoutManualSchedule.visibility = View.GONE
            } else {
                // Auto-schedule OFF - show manual UI
                binding.layoutManualSchedule.visibility = View.VISIBLE
            }
        }

        // Initial visibility based on switch state (default is checked)
        binding.layoutManualSchedule.visibility = if (binding.switchAutoSchedule.isChecked) View.GONE else View.VISIBLE
    }

    private fun setupObservers() {
        viewModel.taskActionState.observe(this) { state ->
            when (state) {
                is UiState.Loading -> binding.progressBar.visibility = View.VISIBLE
                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    viewModel.resetActionState()
                    finish()
                }
                is UiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_LONG).show()
                }
                UiState.Idle -> binding.progressBar.visibility = View.GONE
            }
        }

        viewModel.scheduleError.observe(this) { state ->
            when (state) {
                is UiState.Loading -> binding.progressBar.visibility = View.VISIBLE
                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    when (val result = state.data) {
                        is com.calendartodo.app.data.repository.ScheduleResult.Success -> {
                            // This shouldn't happen as success cases are handled in taskActionState
                        }
                        is com.calendartodo.app.data.repository.ScheduleResult.NoSlotFound -> {
                            showScheduleErrorDialog(result.task, result.suggestions)
                        }
                    }
                    viewModel.resetScheduleError()
                }
                is UiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_LONG).show()
                    viewModel.resetScheduleError()
                }
                UiState.Idle -> binding.progressBar.visibility = View.GONE
            }
        }

        viewModel.subTaskSuggestions.observe(this) { state ->
            when (state) {
                is UiState.Loading -> binding.progressBar.visibility = View.VISIBLE
                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    showSubTaskApprovalDialog(state.data)
                }
                is UiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, "AI Error: ${state.message}", Toast.LENGTH_LONG).show()
                }
                else -> binding.progressBar.visibility = View.GONE
            }
        }

        viewModel.attributeSuggestion.observe(this) { state ->
            when (state) {
                is UiState.Loading -> binding.progressBar.visibility = View.VISIBLE
                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    showAttributeApprovalDialog(state.data)
                }
                is UiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, "AI Error: ${state.message}", Toast.LENGTH_LONG).show()
                }
                else -> binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun showSubTaskApprovalDialog(suggestions: List<SubTaskSuggestion>) {
        val dialogBinding = DialogSubtaskApprovalBinding.inflate(layoutInflater)
        val adapter = SubTaskApprovalAdapter(suggestions.toMutableList())
        dialogBinding.recyclerSubtasks.layoutManager = LinearLayoutManager(this)
        dialogBinding.recyclerSubtasks.adapter = adapter

        AlertDialog.Builder(this)
            .setTitle("Review AI-Generated Subtasks")
            .setView(dialogBinding.root)
            .setPositiveButton("Approve Selected") { _, _ ->
                val approved = adapter.getApprovedSuggestions()
                val parentTask = buildTaskFromForm()
                viewModel.addTaskWithSubTasks(parentTask, approved)
                viewModel.resetSubTaskState()
            }
            .setNegativeButton("Skip Subtasks") { _, _ ->
                viewModel.addTask(buildTaskFromForm(), false)
                viewModel.resetSubTaskState()
            }
            .show()
    }

    private fun showAttributeApprovalDialog(suggestedTask: Task) {
        AlertDialog.Builder(this)
            .setTitle("AI Suggested Attributes")
            .setMessage(
                "Estimated time: ${suggestedTask.estimatedMinutes} min\n" +
                "Priority: ${suggestedTask.priority}\n" +
                "Type: ${suggestedTask.taskType}\n" +
                "Days: ${suggestedTask.allowedDaysOfWeek.joinToString()}"
            )
            .setPositiveButton("Apply") { _, _ ->
                applyAttributeSuggestion(suggestedTask)
                viewModel.resetAttributeState()
            }
            .setNegativeButton("Discard") { _, _ ->
                viewModel.resetAttributeState()
            }
            .show()
    }

    private fun applyAttributeSuggestion(task: Task) {
        binding.editEstimatedMinutes.setText(task.estimatedMinutes.toString())
        // Priority selection removed
    }

    private fun buildTaskFromForm(): Task {
        val allowedDays = mutableListOf<Int>().apply {
            if (binding.chipSun.isChecked) add(1)
            if (binding.chipMon.isChecked) add(2)
            if (binding.chipTue.isChecked) add(3)
            if (binding.chipWed.isChecked) add(4)
            if (binding.chipThu.isChecked) add(5)
            if (binding.chipFri.isChecked) add(6)
            if (binding.chipSat.isChecked) add(7)
        }
        val allowedSlots = mutableListOf<Int>().apply {
            if (binding.chipSlot1.isChecked) add(1)
            if (binding.chipSlot2.isChecked) add(2)
            if (binding.chipSlot3.isChecked) add(3)
            if (binding.chipSlot4.isChecked) add(4)
            if (binding.chipSlot5.isChecked) add(5)
            if (binding.chipSlot6.isChecked) add(6)
        }
        val recurrencePos = binding.spinnerRecurrence.selectedItemPosition
        val recurrenceType = when (recurrencePos) {
            1 -> RecurrenceType.DAILY
            2 -> RecurrenceType.WEEKLY
            3 -> RecurrenceType.MONTHLY
            4 -> RecurrenceType.CUSTOM
            else -> RecurrenceType.NONE
        }
        val recurrenceInterval = binding.editRecurrenceInterval.text.toString().toIntOrNull() ?: 1

        return Task(
            title = binding.editTitle.text.toString().trim(),
            description = binding.editDescription.text.toString().trim(),
            estimatedMinutes = binding.editEstimatedMinutes.text.toString().toIntOrNull() ?: 60,
            priority = Priority.MEDIUM, // Default priority since spinner removed
            taskType = TaskType.WORK,
            allowedDaysOfWeek = allowedDays.ifEmpty { listOf(2, 3, 4, 5, 6) },
            allowedSlotTypes = allowedSlots.map { "SLOT$it" }.ifEmpty { listOf("SLOT1", "SLOT2", "SLOT3", "SLOT4", "SLOT5", "SLOT6") },
            deadline = selectedDeadlineDate,
            recurrenceType = recurrenceType,
            recurrenceInterval = recurrenceInterval,
            recurrenceEndDate = selectedRecurrenceEndDate
        )
    }

    private fun updateStartTimeDisplay() {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, selectedManualStartHour)
            set(Calendar.MINUTE, selectedManualStartMinute)
        }
        binding.editStartTime.setText(timeFormat.format(cal.time))
    }

    private fun createManualScheduledTask(task: Task): Task {
        val dateMs = selectedManualScheduleDate ?: System.currentTimeMillis()

        val cal = Calendar.getInstance().apply {
            timeInMillis = dateMs
            set(Calendar.HOUR_OF_DAY, selectedManualStartHour)
            set(Calendar.MINUTE, selectedManualStartMinute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        val scheduledStartTime = cal.timeInMillis
        val scheduledEndTime = scheduledStartTime + (task.estimatedMinutes * 60_000L)

        val scheduledDayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
        val updatedAllowedDays = task.allowedDaysOfWeek.toMutableList().apply {
            if (!contains(scheduledDayOfWeek)) add(scheduledDayOfWeek)
        }

        // Determine which slot this start time falls into for allowedSlotTypes
        val slotStartHours = listOf(7, 10, 13, 16, 19, 22)
        val slotEndHours   = listOf(9, 12, 15, 18, 21, 24)
        val slotIndex = slotStartHours.indices.firstOrNull { i ->
            selectedManualStartHour >= slotStartHours[i] && selectedManualStartHour < slotEndHours[i]
        } ?: 1
        val selectedSlotType = "SLOT${slotIndex + 1}"
        val updatedAllowedSlots = task.allowedSlotTypes.toMutableList().apply {
            if (!contains(selectedSlotType)) add(selectedSlotType)
        }

        return task.copy(
            scheduledStartTime = scheduledStartTime,
            scheduledEndTime = scheduledEndTime,
            allowedDaysOfWeek = updatedAllowedDays,
            allowedSlotTypes = updatedAllowedSlots
        )
    }

    private fun showScheduleErrorDialog(task: Task, suggestions: List<com.calendartodo.app.data.repository.SlotSuggestion>) {
        val message = StringBuilder()
            .appendLine("Could not find a suitable time slot for task \"${task.title}\" based on your preferences.")
            .appendLine("Task requires ${task.estimatedMinutes} minutes.")
            .appendLine()
        
        if (suggestions.isNotEmpty()) {
            message.appendLine("Here are some alternative options:")
            suggestions.forEachIndexed { index, suggestion ->
                val dateStr = dateFormat.format(Date(suggestion.date))
                message.appendLine("${index + 1}. $dateStr - ${suggestion.slotLabel}")
            }
            message.appendLine()
            message.appendLine("Suggestions:")
            message.appendLine("• Try selecting different time slots")
            message.appendLine("• Allow more days of the week")
            message.appendLine("• Reduce the estimated time")
        } else {
            message.appendLine("No suitable alternatives found in the next 7 days.")
            message.appendLine("Try adjusting your preferences.")
        }

        AlertDialog.Builder(this)
            .setTitle("Scheduling Failed")
            .setMessage(message.toString())
            .setPositiveButton("OK") { _, _ ->
                // Stay on the screen so user can adjust preferences
            }
            .setNegativeButton("Cancel Task") { _, _ ->
                finish()
            }
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
