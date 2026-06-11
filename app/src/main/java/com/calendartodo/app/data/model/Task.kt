package com.calendartodo.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.calendartodo.app.data.db.Converters

enum class TaskStatus { PENDING, IN_PROGRESS, PARTIAL, COMPLETED, RESCHEDULED }
enum class TaskType { WORK, PERSONAL }
enum class Priority { LOW, MEDIUM, HIGH }
enum class RecurrenceType { NONE, DAILY, WEEKLY, MONTHLY, CUSTOM }

@Entity(tableName = "tasks")
@TypeConverters(Converters::class)
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val estimatedMinutes: Int = 60,
    val priority: Priority = Priority.MEDIUM,
    val taskType: TaskType = TaskType.WORK,
    val status: TaskStatus = TaskStatus.PENDING,
    val allowedDaysOfWeek: List<Int> = listOf(1, 2, 3, 4, 5),
    val allowedSlotTypes: List<String> = listOf("WORK"),
    val dependsOnTaskIds: List<Long> = emptyList(),
    val successorTaskIds: List<Long> = emptyList(),
    val scheduledStartTime: Long? = null,
    val scheduledEndTime: Long? = null,
    val deadline: Long? = null,
    val completedAt: Long? = null,
    val progressPercent: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val parentTaskId: Long? = null,
    val isSubTask: Boolean = false,
    val approvalStatus: ApprovalStatus = ApprovalStatus.APPROVED,
    val geminiSuggested: Boolean = false,
    val notificationId: Int = 0,
    val recurrenceType: RecurrenceType = RecurrenceType.NONE,
    val recurrenceInterval: Int = 1,
    val recurrenceEndDate: Long? = null,
    val recurrenceParentId: Long? = null,
    val recurrenceIndex: Int = 0
)

enum class ApprovalStatus { PENDING_APPROVAL, APPROVED, REJECTED }
