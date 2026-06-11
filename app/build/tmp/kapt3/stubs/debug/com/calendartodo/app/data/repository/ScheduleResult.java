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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/calendartodo/app/data/repository/ScheduleResult;", "", "()V", "NoSlotFound", "Success", "Lcom/calendartodo/app/data/repository/ScheduleResult$NoSlotFound;", "Lcom/calendartodo/app/data/repository/ScheduleResult$Success;", "app_debug"})
public abstract class ScheduleResult {
    
    private ScheduleResult() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0017"}, d2 = {"Lcom/calendartodo/app/data/repository/ScheduleResult$NoSlotFound;", "Lcom/calendartodo/app/data/repository/ScheduleResult;", "task", "Lcom/calendartodo/app/data/model/Task;", "suggestions", "", "Lcom/calendartodo/app/data/repository/SlotSuggestion;", "(Lcom/calendartodo/app/data/model/Task;Ljava/util/List;)V", "getSuggestions", "()Ljava/util/List;", "getTask", "()Lcom/calendartodo/app/data/model/Task;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class NoSlotFound extends com.calendartodo.app.data.repository.ScheduleResult {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.data.model.Task task = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.calendartodo.app.data.repository.SlotSuggestion> suggestions = null;
        
        public NoSlotFound(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
        java.util.List<com.calendartodo.app.data.repository.SlotSuggestion> suggestions) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.Task getTask() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.calendartodo.app.data.repository.SlotSuggestion> getSuggestions() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.Task component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.calendartodo.app.data.repository.SlotSuggestion> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.repository.ScheduleResult.NoSlotFound copy(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
        java.util.List<com.calendartodo.app.data.repository.SlotSuggestion> suggestions) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/calendartodo/app/data/repository/ScheduleResult$Success;", "Lcom/calendartodo/app/data/repository/ScheduleResult;", "task", "Lcom/calendartodo/app/data/model/Task;", "(Lcom/calendartodo/app/data/model/Task;)V", "getTask", "()Lcom/calendartodo/app/data/model/Task;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class Success extends com.calendartodo.app.data.repository.ScheduleResult {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.data.model.Task task = null;
        
        public Success(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.Task task) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.Task getTask() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.Task component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.repository.ScheduleResult.Success copy(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.Task task) {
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
}