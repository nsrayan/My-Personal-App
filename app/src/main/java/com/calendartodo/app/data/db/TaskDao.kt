package com.calendartodo.app.data.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.calendartodo.app.data.model.ApprovalStatus
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks ORDER BY scheduledStartTime ASC, createdAt ASC")
    fun getAllTasks(): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Long): Task?

    @Query("SELECT * FROM tasks WHERE id = :id")
    fun getTaskByIdAsLiveData(id: Long): LiveData<Task?>

    @Query("SELECT * FROM tasks WHERE scheduledStartTime >= :dayStart AND scheduledStartTime < :dayEnd ORDER BY scheduledStartTime ASC")
    fun getTasksForDay(dayStart: Long, dayEnd: Long): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE scheduledStartTime >= :dayStart AND scheduledStartTime < :dayEnd ORDER BY scheduledStartTime ASC")
    fun getTasksForDayFlow(dayStart: Long, dayEnd: Long): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE scheduledStartTime >= :weekStart AND scheduledStartTime < :weekEnd ORDER BY scheduledStartTime ASC")
    fun getTasksForWeek(weekStart: Long, weekEnd: Long): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE scheduledStartTime >= :weekStart AND scheduledStartTime < :weekEnd ORDER BY scheduledStartTime ASC")
    fun getTasksForWeekFlow(weekStart: Long, weekEnd: Long): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE scheduledStartTime >= :monthStart AND scheduledStartTime < :monthEnd ORDER BY scheduledStartTime ASC")
    fun getTasksForMonth(monthStart: Long, monthEnd: Long): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE scheduledStartTime >= :monthStart AND scheduledStartTime < :monthEnd ORDER BY scheduledStartTime ASC")
    fun getTasksForMonthFlow(monthStart: Long, monthEnd: Long): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE parentTaskId = :parentId ORDER BY scheduledStartTime ASC")
    fun getSubTasksForTask(parentId: Long): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE parentTaskId = :parentId ORDER BY scheduledStartTime ASC")
    suspend fun getSubTasksForTaskSync(parentId: Long): List<Task>

    @Query("SELECT * FROM tasks WHERE approvalStatus = :status")
    fun getTasksByApprovalStatus(status: ApprovalStatus): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE status NOT IN ('COMPLETED') AND scheduledEndTime < :now AND scheduledEndTime IS NOT NULL")
    suspend fun getOverdueTasks(now: Long): List<Task>

    @Query("SELECT * FROM tasks WHERE status NOT IN ('COMPLETED') AND scheduledEndTime IS NULL")
    suspend fun getUnscheduledTasks(): List<Task>

    @Query("UPDATE tasks SET status = :status WHERE id = :id")
    suspend fun updateTaskStatus(id: Long, status: TaskStatus)

    @Query("UPDATE tasks SET progressPercent = :progress WHERE id = :id")
    suspend fun updateTaskProgress(id: Long, progress: Int)

    @Query("UPDATE tasks SET scheduledStartTime = :start, scheduledEndTime = :end WHERE id = :id")
    suspend fun rescheduleTask(id: Long, start: Long, end: Long)

    @Query("UPDATE tasks SET approvalStatus = :status WHERE id = :id")
    suspend fun updateApprovalStatus(id: Long, status: ApprovalStatus)

    @Query("SELECT * FROM tasks WHERE scheduledStartTime < :end AND scheduledEndTime > :start AND status NOT IN ('COMPLETED') ORDER BY scheduledStartTime ASC")
    suspend fun getScheduledTasksInRange(start: Long, end: Long): List<Task>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<Task>): List<Long>

    @Update
    suspend fun updateTask(task: Task)

    @Delete
    suspend fun deleteTask(task: Task)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: Long)

    @Query("DELETE FROM tasks WHERE status = 'COMPLETED' AND completedAt < :olderThanTimestamp")
    suspend fun deleteOldCompletedTasks(olderThanTimestamp: Long)

    @Query("SELECT * FROM tasks WHERE isSubTask = 0 AND approvalStatus = 'APPROVED' ORDER BY createdAt DESC")
    fun getParentTasks(): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE recurrenceParentId = :parentId ORDER BY recurrenceIndex ASC")
    fun getRecurringInstances(parentId: Long): LiveData<List<Task>>

    @Query("SELECT * FROM tasks WHERE recurrenceParentId = :parentId ORDER BY recurrenceIndex ASC")
    suspend fun getRecurringInstancesSync(parentId: Long): List<Task>
}
