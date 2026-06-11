package com.calendartodo.app.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.calendartodo.app.data.db.Converters;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bM\b\u0087\b\u0018\u00002\u00020\u0001B\u00b7\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001c\u0012\b\b\u0002\u0010 \u001a\u00020\b\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\b\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\b\u00a2\u0006\u0002\u0010\'J\t\u0010N\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u00c6\u0003J\u000f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u00c6\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\u0010\u0010R\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\t\u0010U\u001a\u00020\bH\u00c6\u0003J\t\u0010V\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\t\u0010X\u001a\u00020\u001cH\u00c6\u0003J\t\u0010Y\u001a\u00020\u0005H\u00c6\u0003J\t\u0010Z\u001a\u00020\u001eH\u00c6\u0003J\t\u0010[\u001a\u00020\u001cH\u00c6\u0003J\t\u0010\\\u001a\u00020\bH\u00c6\u0003J\t\u0010]\u001a\u00020\"H\u00c6\u0003J\t\u0010^\u001a\u00020\bH\u00c6\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\u0010\u0010`\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\t\u0010a\u001a\u00020\bH\u00c6\u0003J\t\u0010b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010c\u001a\u00020\bH\u00c6\u0003J\t\u0010d\u001a\u00020\nH\u00c6\u0003J\t\u0010e\u001a\u00020\fH\u00c6\u0003J\t\u0010f\u001a\u00020\u000eH\u00c6\u0003J\u000f\u0010g\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u00c6\u0003J\u000f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\u00c2\u0002\u0010i\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010&\u001a\u00020\bH\u00c6\u0001\u00a2\u0006\u0002\u0010jJ\u0013\u0010k\u001a\u00020\u001c2\b\u0010l\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010m\u001a\u00020\bH\u00d6\u0001J\t\u0010n\u001a\u00020\u0005H\u00d6\u0001R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010\u0019\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\b2\u0010.R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001f\u001a\u00020\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u00101R\u0011\u0010\u001b\u001a\u00020\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u00109R\u0011\u0010 \u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u00107R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\b<\u0010.R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0018\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u00107R\u0015\u0010$\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\b@\u0010.R\u0011\u0010&\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u00107R\u0011\u0010#\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u00107R\u0015\u0010%\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\bC\u0010.R\u0011\u0010!\u001a\u00020\"\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\bF\u0010.R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\bG\u0010.R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010)R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u00105\u00a8\u0006o"}, d2 = {"Lcom/calendartodo/app/data/model/Task;", "", "id", "", "title", "", "description", "estimatedMinutes", "", "priority", "Lcom/calendartodo/app/data/model/Priority;", "taskType", "Lcom/calendartodo/app/data/model/TaskType;", "status", "Lcom/calendartodo/app/data/model/TaskStatus;", "allowedDaysOfWeek", "", "allowedSlotTypes", "dependsOnTaskIds", "successorTaskIds", "scheduledStartTime", "scheduledEndTime", "deadline", "completedAt", "progressPercent", "createdAt", "parentTaskId", "isSubTask", "", "approvalStatus", "Lcom/calendartodo/app/data/model/ApprovalStatus;", "geminiSuggested", "notificationId", "recurrenceType", "Lcom/calendartodo/app/data/model/RecurrenceType;", "recurrenceInterval", "recurrenceEndDate", "recurrenceParentId", "recurrenceIndex", "(JLjava/lang/String;Ljava/lang/String;ILcom/calendartodo/app/data/model/Priority;Lcom/calendartodo/app/data/model/TaskType;Lcom/calendartodo/app/data/model/TaskStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;IJLjava/lang/Long;ZLcom/calendartodo/app/data/model/ApprovalStatus;ZILcom/calendartodo/app/data/model/RecurrenceType;ILjava/lang/Long;Ljava/lang/Long;I)V", "getAllowedDaysOfWeek", "()Ljava/util/List;", "getAllowedSlotTypes", "getApprovalStatus", "()Lcom/calendartodo/app/data/model/ApprovalStatus;", "getCompletedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedAt", "()J", "getDeadline", "getDependsOnTaskIds", "getDescription", "()Ljava/lang/String;", "getEstimatedMinutes", "()I", "getGeminiSuggested", "()Z", "getId", "getNotificationId", "getParentTaskId", "getPriority", "()Lcom/calendartodo/app/data/model/Priority;", "getProgressPercent", "getRecurrenceEndDate", "getRecurrenceIndex", "getRecurrenceInterval", "getRecurrenceParentId", "getRecurrenceType", "()Lcom/calendartodo/app/data/model/RecurrenceType;", "getScheduledEndTime", "getScheduledStartTime", "getStatus", "()Lcom/calendartodo/app/data/model/TaskStatus;", "getSuccessorTaskIds", "getTaskType", "()Lcom/calendartodo/app/data/model/TaskType;", "getTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;Ljava/lang/String;ILcom/calendartodo/app/data/model/Priority;Lcom/calendartodo/app/data/model/TaskType;Lcom/calendartodo/app/data/model/TaskStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;IJLjava/lang/Long;ZLcom/calendartodo/app/data/model/ApprovalStatus;ZILcom/calendartodo/app/data/model/RecurrenceType;ILjava/lang/Long;Ljava/lang/Long;I)Lcom/calendartodo/app/data/model/Task;", "equals", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "tasks")
@androidx.room.TypeConverters(value = {com.calendartodo.app.data.db.Converters.class})
public final class Task {
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final long id = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String description = null;
    private final int estimatedMinutes = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.model.Priority priority = null;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.model.TaskType taskType = null;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.model.TaskStatus status = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Integer> allowedDaysOfWeek = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> allowedSlotTypes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Long> dependsOnTaskIds = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Long> successorTaskIds = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long scheduledStartTime = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long scheduledEndTime = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long deadline = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long completedAt = null;
    private final int progressPercent = 0;
    private final long createdAt = 0L;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long parentTaskId = null;
    private final boolean isSubTask = false;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.model.ApprovalStatus approvalStatus = null;
    private final boolean geminiSuggested = false;
    private final int notificationId = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.model.RecurrenceType recurrenceType = null;
    private final int recurrenceInterval = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long recurrenceEndDate = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long recurrenceParentId = null;
    private final int recurrenceIndex = 0;
    
    public Task(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, int estimatedMinutes, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Priority priority, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskType taskType, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskStatus status, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> allowedDaysOfWeek, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> allowedSlotTypes, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Long> dependsOnTaskIds, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Long> successorTaskIds, @org.jetbrains.annotations.Nullable()
    java.lang.Long scheduledStartTime, @org.jetbrains.annotations.Nullable()
    java.lang.Long scheduledEndTime, @org.jetbrains.annotations.Nullable()
    java.lang.Long deadline, @org.jetbrains.annotations.Nullable()
    java.lang.Long completedAt, int progressPercent, long createdAt, @org.jetbrains.annotations.Nullable()
    java.lang.Long parentTaskId, boolean isSubTask, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.ApprovalStatus approvalStatus, boolean geminiSuggested, int notificationId, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.RecurrenceType recurrenceType, int recurrenceInterval, @org.jetbrains.annotations.Nullable()
    java.lang.Long recurrenceEndDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long recurrenceParentId, int recurrenceIndex) {
        super();
    }
    
    public final long getId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescription() {
        return null;
    }
    
    public final int getEstimatedMinutes() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.Priority getPriority() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.TaskType getTaskType() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.TaskStatus getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> getAllowedDaysOfWeek() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getAllowedSlotTypes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Long> getDependsOnTaskIds() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Long> getSuccessorTaskIds() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getScheduledStartTime() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getScheduledEndTime() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getDeadline() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getCompletedAt() {
        return null;
    }
    
    public final int getProgressPercent() {
        return 0;
    }
    
    public final long getCreatedAt() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getParentTaskId() {
        return null;
    }
    
    public final boolean isSubTask() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.ApprovalStatus getApprovalStatus() {
        return null;
    }
    
    public final boolean getGeminiSuggested() {
        return false;
    }
    
    public final int getNotificationId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.RecurrenceType getRecurrenceType() {
        return null;
    }
    
    public final int getRecurrenceInterval() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getRecurrenceEndDate() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getRecurrenceParentId() {
        return null;
    }
    
    public final int getRecurrenceIndex() {
        return 0;
    }
    
    public final long component1() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Long> component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Long> component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component15() {
        return null;
    }
    
    public final int component16() {
        return 0;
    }
    
    public final long component17() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component18() {
        return null;
    }
    
    public final boolean component19() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.ApprovalStatus component20() {
        return null;
    }
    
    public final boolean component21() {
        return false;
    }
    
    public final int component22() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.RecurrenceType component23() {
        return null;
    }
    
    public final int component24() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component25() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component26() {
        return null;
    }
    
    public final int component27() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.Priority component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.TaskType component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.TaskStatus component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.Task copy(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, int estimatedMinutes, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Priority priority, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskType taskType, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskStatus status, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> allowedDaysOfWeek, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> allowedSlotTypes, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Long> dependsOnTaskIds, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Long> successorTaskIds, @org.jetbrains.annotations.Nullable()
    java.lang.Long scheduledStartTime, @org.jetbrains.annotations.Nullable()
    java.lang.Long scheduledEndTime, @org.jetbrains.annotations.Nullable()
    java.lang.Long deadline, @org.jetbrains.annotations.Nullable()
    java.lang.Long completedAt, int progressPercent, long createdAt, @org.jetbrains.annotations.Nullable()
    java.lang.Long parentTaskId, boolean isSubTask, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.ApprovalStatus approvalStatus, boolean geminiSuggested, int notificationId, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.RecurrenceType recurrenceType, int recurrenceInterval, @org.jetbrains.annotations.Nullable()
    java.lang.Long recurrenceEndDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long recurrenceParentId, int recurrenceIndex) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}