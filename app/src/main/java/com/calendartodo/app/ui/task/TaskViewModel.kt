package com.calendartodo.app.ui.task

import androidx.lifecycle.*
import com.calendartodo.app.data.datastore.SettingsDataStore
import com.calendartodo.app.data.model.*
import com.calendartodo.app.data.remote.GeminiRepository
import com.calendartodo.app.data.remote.GeminiResult
import com.calendartodo.app.data.remote.SubTaskSuggestion
import com.calendartodo.app.data.repository.TaskRepository
import com.calendartodo.app.notifications.AlarmScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UiState<out T> {
    object Idle : UiState<Nothing>()
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository,
    private val geminiRepository: GeminiRepository,
    private val alarmScheduler: AlarmScheduler,
    private val settingsDataStore: SettingsDataStore
) : ViewModel() {

    val allTasks = repository.getAllTasks()
    val parentTasks = repository.getParentTasks()
    val pendingApprovalTasks = repository.getPendingApprovalTasks()

    private val _selectedDate = MutableLiveData(System.currentTimeMillis())
    val selectedDate: LiveData<Long> = _selectedDate

    // Filtered tasks that react to both date changes and show/hide completed preference
    val tasksForSelectedDay: LiveData<List<Task>> = _selectedDate.switchMap { date ->
        combine(
            repository.getTasksForDayFlow(date),
            settingsDataStore.showCompletedDaily
        ) { tasks, showCompleted ->
            if (showCompleted) tasks else tasks.filter { it.status != TaskStatus.COMPLETED }
        }.asLiveData()
    }

    val tasksForSelectedWeek: LiveData<List<Task>> = _selectedDate.switchMap { date ->
        combine(
            repository.getTasksForWeekFlow(date),
            settingsDataStore.showCompletedWeekly
        ) { tasks, showCompleted ->
            if (showCompleted) tasks else tasks.filter { it.status != TaskStatus.COMPLETED }
        }.asLiveData()
    }

    val tasksForSelectedMonth: LiveData<List<Task>> = _selectedDate.switchMap { date ->
        combine(
            repository.getTasksForMonthFlow(date),
            settingsDataStore.showCompletedMonthly
        ) { tasks, showCompleted ->
            if (showCompleted) tasks else tasks.filter { it.status != TaskStatus.COMPLETED }
        }.asLiveData()
    }

    // Toggle methods for show/hide completed tasks
    fun setShowCompletedDaily(show: Boolean) {
        viewModelScope.launch { settingsDataStore.setShowCompletedDaily(show) }
    }

    fun setShowCompletedWeekly(show: Boolean) {
        viewModelScope.launch { settingsDataStore.setShowCompletedWeekly(show) }
    }

    fun setShowCompletedMonthly(show: Boolean) {
        viewModelScope.launch { settingsDataStore.setShowCompletedMonthly(show) }
    }

    private val _subTaskSuggestions = MutableLiveData<UiState<List<SubTaskSuggestion>>>(UiState.Idle)
    val subTaskSuggestions: LiveData<UiState<List<SubTaskSuggestion>>> = _subTaskSuggestions

    private val _attributeSuggestion = MutableLiveData<UiState<Task>>(UiState.Idle)
    val attributeSuggestion: LiveData<UiState<Task>> = _attributeSuggestion

    private val _taskActionState = MutableLiveData<UiState<Unit>>(UiState.Idle)
    val taskActionState: LiveData<UiState<Unit>> = _taskActionState

    private val _scheduleError = MutableLiveData<UiState<com.calendartodo.app.data.repository.ScheduleResult>>(UiState.Idle)
    val scheduleError: LiveData<UiState<com.calendartodo.app.data.repository.ScheduleResult>> = _scheduleError

    fun resetScheduleError() { _scheduleError.value = UiState.Idle }

    fun selectDate(dateMs: Long) { _selectedDate.value = dateMs }

    // Navigation event to switch to daily view
    private val _navigateToDaily = MutableLiveData<Boolean>()
    val navigateToDaily: LiveData<Boolean> = _navigateToDaily

    fun navigateToDailyView() { _navigateToDaily.value = true }
    fun onNavigationHandled() { _navigateToDaily.value = false }

    fun addTask(task: Task, generateSubTasks: Boolean) {
        viewModelScope.launch {
            _taskActionState.value = UiState.Loading
            try {
                val taskId = repository.insertTask(task)
                val savedTask = task.copy(id = taskId)
                
                // Check if task is already manually scheduled
                val finalTask = if (savedTask.scheduledStartTime != null && savedTask.scheduledEndTime != null) {
                    // Task is already manually scheduled, skip auto-scheduling
                    alarmScheduler.scheduleReminder(savedTask)
                    savedTask
                } else {
                    // Auto-schedule the task
                    val scheduleResult = repository.scheduleTask(savedTask)
                    
                    when (scheduleResult) {
                        is com.calendartodo.app.data.repository.ScheduleResult.Success -> {
                            alarmScheduler.scheduleReminder(scheduleResult.task)
                            scheduleResult.task
                        }
                        is com.calendartodo.app.data.repository.ScheduleResult.NoSlotFound -> {
                            _scheduleError.value = UiState.Success(scheduleResult)
                            return@launch // Exit early, don't proceed with subtasks
                        }
                    }
                }
                
                // Continue with subtask generation if enabled
                if (generateSubTasks) {
                    generateSubTasksForTask(finalTask)
                } else {
                    _taskActionState.value = UiState.Success(Unit)
                }
            } catch (e: Exception) {
                _taskActionState.value = UiState.Error(e.message ?: "Failed to add task")
            }
        }
    }

    fun generateSubTasksForTask(task: Task) {
        viewModelScope.launch {
            _subTaskSuggestions.value = UiState.Loading
            when (val result = geminiRepository.generateSubTasks(task)) {
                is GeminiResult.Success -> _subTaskSuggestions.value = UiState.Success(result.data)
                is GeminiResult.Error -> _subTaskSuggestions.value = UiState.Error(result.message)
            }
        }
    }

    fun suggestAttributesForTask(task: Task) {
        viewModelScope.launch {
            _attributeSuggestion.value = UiState.Loading
            when (val result = geminiRepository.suggestAttributes(task)) {
                is GeminiResult.Success -> _attributeSuggestion.value = UiState.Success(result.data)
                is GeminiResult.Error -> _attributeSuggestion.value = UiState.Error(result.message)
            }
        }
    }

    fun addTaskWithSubTasks(parentTask: Task, suggestions: List<SubTaskSuggestion>) {
        viewModelScope.launch {
            _taskActionState.value = UiState.Loading
            try {
                val parentId = repository.insertTask(parentTask)
                val saved = parentTask.copy(id = parentId)
                val scheduleResult = repository.scheduleTask(saved)
                
                when (scheduleResult) {
                    is com.calendartodo.app.data.repository.ScheduleResult.Success -> {
                        alarmScheduler.scheduleReminder(scheduleResult.task)
                        if (suggestions.isNotEmpty()) {
                            doApproveSubTasks(scheduleResult.task, suggestions)
                        } else {
                            _taskActionState.value = UiState.Success(Unit)
                        }
                    }
                    is com.calendartodo.app.data.repository.ScheduleResult.NoSlotFound -> {
                        _scheduleError.value = UiState.Success(scheduleResult)
                    }
                }
            } catch (e: Exception) {
                _taskActionState.value = UiState.Error(e.message ?: "Failed to save task")
            }
        }
    }

    fun approveSubTasks(parentTask: Task, suggestions: List<SubTaskSuggestion>) {
        viewModelScope.launch { doApproveSubTasks(parentTask, suggestions) }
    }

    private suspend fun doApproveSubTasks(parentTask: Task, suggestions: List<SubTaskSuggestion>) {
        val subTasks = suggestions.map { s ->
            Task(
                title = s.title,
                description = s.description,
                estimatedMinutes = s.estimatedMinutes,
                priority = s.priority,
                taskType = s.taskType,
                allowedDaysOfWeek = s.allowedDaysOfWeek,
                allowedSlotTypes = s.allowedSlotTypes,
                parentTaskId = parentTask.id,
                isSubTask = true,
                approvalStatus = ApprovalStatus.APPROVED,
                geminiSuggested = true,
                dependsOnTaskIds = emptyList(),
                successorTaskIds = emptyList()
            )
        }
        val ids = repository.insertTasks(subTasks)
        ids.zip(subTasks).forEach { (id, sub) ->
            val scheduleResult = repository.scheduleTask(sub.copy(id = id))
            when (scheduleResult) {
                is com.calendartodo.app.data.repository.ScheduleResult.Success -> {
                    alarmScheduler.scheduleReminder(scheduleResult.task)
                }
                is com.calendartodo.app.data.repository.ScheduleResult.NoSlotFound -> {
                    // For subtasks, we'll just skip scheduling if no slot found
                    // Could also show a warning or handle differently
                }
            }
        }
        _taskActionState.value = UiState.Success(Unit)
    }

    fun approveTask(taskId: Long) {
        viewModelScope.launch {
            repository.updateApprovalStatus(taskId, ApprovalStatus.APPROVED)
            val task = repository.getTaskById(taskId) ?: return@launch
            val scheduleResult = repository.scheduleTask(task)
            when (scheduleResult) {
                is com.calendartodo.app.data.repository.ScheduleResult.Success -> {
                    alarmScheduler.scheduleReminder(scheduleResult.task)
                }
                is com.calendartodo.app.data.repository.ScheduleResult.NoSlotFound -> {
                    // Task approved but couldn't be scheduled
                    // Could show notification or handle differently
                }
            }
        }
    }

    fun rejectTask(taskId: Long) {
        viewModelScope.launch {
            repository.updateApprovalStatus(taskId, ApprovalStatus.REJECTED)
        }
    }

    fun updateTaskStatus(taskId: Long, status: TaskStatus) {
        viewModelScope.launch { repository.updateTaskStatus(taskId, status) }
    }

    fun updateProgress(taskId: Long, progress: Int) {
        viewModelScope.launch { repository.updateTaskProgress(taskId, progress) }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            alarmScheduler.cancelReminder(task)
            repository.deleteTask(task)
        }
    }

    fun getSubTasksForTask(parentId: Long) = repository.getSubTasksForTask(parentId)

    fun getTaskById(taskId: Long) = repository.getTaskByIdAsLiveData(taskId)

    fun updateTask(task: Task) {
        viewModelScope.launch {
            _taskActionState.value = UiState.Loading
            try {
                alarmScheduler.cancelReminder(task)
                if (task.scheduledStartTime != null) {
                    // Manual schedule — save as-is and set alarm
                    repository.updateTask(task)
                    alarmScheduler.scheduleReminder(task)
                } else {
                    // Auto schedule — persist the updated attributes first, then find a slot
                    repository.updateTask(task)
                    val scheduleResult = repository.scheduleTask(task)
                    when (scheduleResult) {
                        is com.calendartodo.app.data.repository.ScheduleResult.Success -> {
                            alarmScheduler.scheduleReminder(scheduleResult.task)
                        }
                        is com.calendartodo.app.data.repository.ScheduleResult.NoSlotFound -> {
                            _scheduleError.value = UiState.Success(scheduleResult)
                            return@launch
                        }
                    }
                }
                _taskActionState.value = UiState.Success(Unit)
            } catch (e: Exception) {
                _taskActionState.value = UiState.Error("Failed to update task: ${e.message}")
            }
        }
    }

    fun resetSubTaskState() { _subTaskSuggestions.value = UiState.Idle }
    fun resetAttributeState() { _attributeSuggestion.value = UiState.Idle }
    fun resetActionState() { _taskActionState.value = UiState.Idle }
}
