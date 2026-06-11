package com.calendartodo.app.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.calendartodo.app.data.model.ApprovalStatus;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskStatus;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000eH\'J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000eH\'J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0005H\'J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0005H\'J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0014\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e2\u0006\u0010\f\u001a\u00020\u0005H\'J\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000e2\u0006\u0010\u001f\u001a\u00020 H\'J$\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000e2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\'J$\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0%2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\'J$\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000e2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\'J$\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0%2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\'J$\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000e2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\'J$\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0%2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\'J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u00a7@\u00a2\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\"\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u00a7@\u00a2\u0006\u0002\u00103J&\u00104\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u00105J\u001e\u00106\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u00a7@\u00a2\u0006\u0002\u00107J\u0016\u00108\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u001e\u00109\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;H\u00a7@\u00a2\u0006\u0002\u0010<J\u001e\u0010=\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020>H\u00a7@\u00a2\u0006\u0002\u0010?\u00a8\u0006@"}, d2 = {"Lcom/calendartodo/app/data/db/TaskDao;", "", "deleteOldCompletedTasks", "", "olderThanTimestamp", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTask", "task", "Lcom/calendartodo/app/data/model/Task;", "(Lcom/calendartodo/app/data/model/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTaskById", "id", "getAllTasks", "Landroidx/lifecycle/LiveData;", "", "getOverdueTasks", "now", "getParentTasks", "getRecurringInstances", "parentId", "getRecurringInstancesSync", "getScheduledTasksInRange", "start", "end", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSubTasksForTask", "getSubTasksForTaskSync", "getTaskById", "getTaskByIdAsLiveData", "getTasksByApprovalStatus", "status", "Lcom/calendartodo/app/data/model/ApprovalStatus;", "getTasksForDay", "dayStart", "dayEnd", "getTasksForDayFlow", "Lkotlinx/coroutines/flow/Flow;", "getTasksForMonth", "monthStart", "monthEnd", "getTasksForMonthFlow", "getTasksForWeek", "weekStart", "weekEnd", "getTasksForWeekFlow", "getUnscheduledTasks", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertTask", "insertTasks", "tasks", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rescheduleTask", "(JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateApprovalStatus", "(JLcom/calendartodo/app/data/model/ApprovalStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTask", "updateTaskProgress", "progress", "", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTaskStatus", "Lcom/calendartodo/app/data/model/TaskStatus;", "(JLcom/calendartodo/app/data/model/TaskStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface TaskDao {
    
    @androidx.room.Query(value = "SELECT * FROM tasks ORDER BY scheduledStartTime ASC, createdAt ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getAllTasks();
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTaskById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.calendartodo.app.data.model.Task> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE id = :id")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<com.calendartodo.app.data.model.Task> getTaskByIdAsLiveData(long id);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE scheduledStartTime >= :dayStart AND scheduledStartTime < :dayEnd ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForDay(long dayStart, long dayEnd);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE scheduledStartTime >= :dayStart AND scheduledStartTime < :dayEnd ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForDayFlow(long dayStart, long dayEnd);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE scheduledStartTime >= :weekStart AND scheduledStartTime < :weekEnd ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForWeek(long weekStart, long weekEnd);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE scheduledStartTime >= :weekStart AND scheduledStartTime < :weekEnd ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForWeekFlow(long weekStart, long weekEnd);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE scheduledStartTime >= :monthStart AND scheduledStartTime < :monthEnd ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForMonth(long monthStart, long monthEnd);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE scheduledStartTime >= :monthStart AND scheduledStartTime < :monthEnd ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForMonthFlow(long monthStart, long monthEnd);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE parentTaskId = :parentId ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getSubTasksForTask(long parentId);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE parentTaskId = :parentId ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSubTasksForTaskSync(long parentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.calendartodo.app.data.model.Task>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE approvalStatus = :status")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksByApprovalStatus(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.ApprovalStatus status);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE status NOT IN (\'COMPLETED\') AND scheduledEndTime < :now AND scheduledEndTime IS NOT NULL")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOverdueTasks(long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.calendartodo.app.data.model.Task>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE status NOT IN (\'COMPLETED\') AND scheduledEndTime IS NULL")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnscheduledTasks(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.calendartodo.app.data.model.Task>> $completion);
    
    @androidx.room.Query(value = "UPDATE tasks SET status = :status WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateTaskStatus(long id, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskStatus status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE tasks SET progressPercent = :progress WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateTaskProgress(long id, int progress, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE tasks SET scheduledStartTime = :start, scheduledEndTime = :end WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object rescheduleTask(long id, long start, long end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE tasks SET approvalStatus = :status WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateApprovalStatus(long id, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.ApprovalStatus status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE scheduledStartTime < :end AND scheduledEndTime > :start AND status NOT IN (\'COMPLETED\') ORDER BY scheduledStartTime ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getScheduledTasksInRange(long start, long end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.calendartodo.app.data.model.Task>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertTasks(@org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.model.Task> tasks, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM tasks WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteTaskById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM tasks WHERE status = \'COMPLETED\' AND completedAt < :olderThanTimestamp")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteOldCompletedTasks(long olderThanTimestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE isSubTask = 0 AND approvalStatus = \'APPROVED\' ORDER BY createdAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getParentTasks();
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE recurrenceParentId = :parentId ORDER BY recurrenceIndex ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getRecurringInstances(long parentId);
    
    @androidx.room.Query(value = "SELECT * FROM tasks WHERE recurrenceParentId = :parentId ORDER BY recurrenceIndex ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRecurringInstancesSync(long parentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.calendartodo.app.data.model.Task>> $completion);
}