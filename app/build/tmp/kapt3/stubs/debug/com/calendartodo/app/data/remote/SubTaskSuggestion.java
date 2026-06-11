package com.calendartodo.app.data.remote;

import com.calendartodo.app.BuildConfig;
import com.calendartodo.app.data.model.Priority;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskType;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import javax.inject.Inject;
import javax.inject.Singleton;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\"\u001a\u00020\bH\u00c6\u0003J\t\u0010#\u001a\u00020\nH\u00c6\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u00c6\u0003J\u000f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u00c6\u0003J{\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u00c6\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020\u0006H\u00d6\u0001J\t\u0010-\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016\u00a8\u0006."}, d2 = {"Lcom/calendartodo/app/data/remote/SubTaskSuggestion;", "", "title", "", "description", "estimatedMinutes", "", "priority", "Lcom/calendartodo/app/data/model/Priority;", "taskType", "Lcom/calendartodo/app/data/model/TaskType;", "allowedDaysOfWeek", "", "allowedSlotTypes", "dependsOnIndex", "successorIndex", "(Ljava/lang/String;Ljava/lang/String;ILcom/calendartodo/app/data/model/Priority;Lcom/calendartodo/app/data/model/TaskType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAllowedDaysOfWeek", "()Ljava/util/List;", "getAllowedSlotTypes", "getDependsOnIndex", "getDescription", "()Ljava/lang/String;", "getEstimatedMinutes", "()I", "getPriority", "()Lcom/calendartodo/app/data/model/Priority;", "getSuccessorIndex", "getTaskType", "()Lcom/calendartodo/app/data/model/TaskType;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class SubTaskSuggestion {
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
    private final java.util.List<java.lang.Integer> allowedDaysOfWeek = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> allowedSlotTypes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Integer> dependsOnIndex = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Integer> successorIndex = null;
    
    public SubTaskSuggestion(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, int estimatedMinutes, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Priority priority, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskType taskType, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> allowedDaysOfWeek, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> allowedSlotTypes, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> dependsOnIndex, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> successorIndex) {
        super();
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
    public final java.util.List<java.lang.Integer> getAllowedDaysOfWeek() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getAllowedSlotTypes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> getDependsOnIndex() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> getSuccessorIndex() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.Priority component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.model.TaskType component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.calendartodo.app.data.remote.SubTaskSuggestion copy(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, int estimatedMinutes, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Priority priority, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskType taskType, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> allowedDaysOfWeek, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> allowedSlotTypes, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> dependsOnIndex, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> successorIndex) {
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