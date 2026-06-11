package com.calendartodo.app.data.repository;

import androidx.lifecycle.LiveData;
import com.calendartodo.app.data.db.TaskDao;
import com.calendartodo.app.data.model.ApprovalStatus;
import com.calendartodo.app.data.model.RecurrenceEngine;
import com.calendartodo.app.data.model.RecurrenceType;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskStatus;
import com.calendartodo.app.data.model.TimeSlotEngine;
import kotlinx.coroutines.flow.Flow;
import java.util.Calendar;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\rJ(\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0016J$\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\rJ,\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001dJ&\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010!\u001a\u00020\u0012H\u0002J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0012H\u0002J\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001dJ\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001dJ\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001d2\u0006\u0010&\u001a\u00020\u0012J\u001a\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001d2\u0006\u0010&\u001a\u00020\u0012J\u0018\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010)\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010*J\u0016\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001d2\u0006\u0010)\u001a\u00020\u0012J\u001a\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001d2\u0006\u0010!\u001a\u00020\u0012J\u001a\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0.2\u0006\u0010!\u001a\u00020\u0012J\u001a\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001d2\u0006\u0010!\u001a\u00020\u0012J\u001a\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0.2\u0006\u0010!\u001a\u00020\u0012J\u001a\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u001d2\u0006\u0010!\u001a\u00020\u0012J\u001a\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0.2\u0006\u0010!\u001a\u00020\u0012J\u0016\u00103\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\"\u00104\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0086@\u00a2\u0006\u0002\u00106J\u000e\u00107\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u00108J\u0016\u00109\u001a\u00020:2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010;\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=H\u0086@\u00a2\u0006\u0002\u0010>J\u0016\u0010?\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010@\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010BJ\u001e\u0010C\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00122\u0006\u0010<\u001a\u00020DH\u0086@\u00a2\u0006\u0002\u0010ER\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006F"}, d2 = {"Lcom/calendartodo/app/data/repository/TaskRepository;", "", "dao", "Lcom/calendartodo/app/data/db/TaskDao;", "(Lcom/calendartodo/app/data/db/TaskDao;)V", "deleteOldCompletedTasks", "", "monthsAgo", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTask", "task", "Lcom/calendartodo/app/data/model/Task;", "(Lcom/calendartodo/app/data/model/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findAlternativeSlots", "", "Lcom/calendartodo/app/data/repository/SlotSuggestion;", "findFreeStartInSlot", "", "slotStartMs", "slotEndMs", "durationMs", "(JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findNextAvailableSlot", "Lkotlin/Pair;", "findSlotOnSpecificDay", "targetDayMs", "(Lcom/calendartodo/app/data/model/Task;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllTasks", "Landroidx/lifecycle/LiveData;", "getAllowedDayRange", "dayStart", "getDayRange", "dateMs", "getDayStart", "getParentTasks", "getPendingApprovalTasks", "getRecurringInstances", "parentId", "getSubTasksForTask", "getTaskById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskByIdAsLiveData", "getTasksForDay", "getTasksForDayFlow", "Lkotlinx/coroutines/flow/Flow;", "getTasksForMonth", "getTasksForMonthFlow", "getTasksForWeek", "getTasksForWeekFlow", "insertTask", "insertTasks", "tasks", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rescheduleOverdueTasks", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheduleTask", "Lcom/calendartodo/app/data/repository/ScheduleResult;", "updateApprovalStatus", "status", "Lcom/calendartodo/app/data/model/ApprovalStatus;", "(JLcom/calendartodo/app/data/model/ApprovalStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTask", "updateTaskProgress", "progress", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTaskStatus", "Lcom/calendartodo/app/data/model/TaskStatus;", "(JLcom/calendartodo/app/data/model/TaskStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class TaskRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.db.TaskDao dao = null;
    
    @javax.inject.Inject()
    public TaskRepository(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.db.TaskDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getAllTasks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getParentTasks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getPendingApprovalTasks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForDay(long dateMs) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForWeek(long dateMs) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForMonth(long dateMs) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForDayFlow(long dateMs) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForWeekFlow(long dateMs) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForMonthFlow(long dateMs) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getSubTasksForTask(long parentId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getRecurringInstances(long parentId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTaskById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.calendartodo.app.data.model.Task> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.calendartodo.app.data.model.Task> getTaskByIdAsLiveData(long id) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertTasks(@org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.model.Task> tasks, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateTaskStatus(long id, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskStatus status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateTaskProgress(long id, int progress, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateApprovalStatus(long id, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.ApprovalStatus status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object scheduleTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.calendartodo.app.data.repository.ScheduleResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object rescheduleOverdueTasks(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Finds the earliest free start time within a slot for a task of [durationMs] milliseconds.
     * Tasks are packed sequentially: the new task starts immediately after the last occupied end.
     * Returns null if the task does not fit before [slotEndMs].
     */
    private final java.lang.Object findFreeStartInSlot(long slotStartMs, long slotEndMs, long durationMs, kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    /**
     * Returns the epoch ms range (dayStart, dayEnd) covering all allowed slots on [dayStart].
     * Used for full-day-blocking tasks whose duration exceeds any single slot.
     */
    private final kotlin.Pair<java.lang.Long, java.lang.Long> getAllowedDayRange(long dayStart, com.calendartodo.app.data.model.Task task) {
        return null;
    }
    
    private final java.lang.Object findSlotOnSpecificDay(com.calendartodo.app.data.model.Task task, long targetDayMs, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Long, java.lang.Long>> $completion) {
        return null;
    }
    
    private final java.lang.Object findNextAvailableSlot(com.calendartodo.app.data.model.Task task, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Long, java.lang.Long>> $completion) {
        return null;
    }
    
    private final kotlin.Pair<java.lang.Long, java.lang.Long> getDayRange(long dateMs) {
        return null;
    }
    
    private final long getDayStart(long dateMs) {
        return 0L;
    }
    
    private final java.lang.Object findAlternativeSlots(com.calendartodo.app.data.model.Task task, kotlin.coroutines.Continuation<? super java.util.List<com.calendartodo.app.data.repository.SlotSuggestion>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteOldCompletedTasks(int monthsAgo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}