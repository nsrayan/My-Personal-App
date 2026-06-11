package com.calendartodo.app.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.calendartodo.app.R;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskStatus;
import com.calendartodo.app.data.model.TimeSlot;
import com.calendartodo.app.databinding.ItemSlotHeaderBinding;
import com.calendartodo.app.databinding.ItemTaskCardBinding;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Lcom/calendartodo/app/ui/adapter/TimelineItem;", "", "()V", "EmptySlot", "SlotHeader", "TaskItem", "Lcom/calendartodo/app/ui/adapter/TimelineItem$EmptySlot;", "Lcom/calendartodo/app/ui/adapter/TimelineItem$SlotHeader;", "Lcom/calendartodo/app/ui/adapter/TimelineItem$TaskItem;", "app_debug"})
public abstract class TimelineItem {
    
    private TimelineItem() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/calendartodo/app/ui/adapter/TimelineItem$EmptySlot;", "Lcom/calendartodo/app/ui/adapter/TimelineItem;", "slot", "Lcom/calendartodo/app/data/model/TimeSlot;", "(Lcom/calendartodo/app/data/model/TimeSlot;)V", "getSlot", "()Lcom/calendartodo/app/data/model/TimeSlot;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class EmptySlot extends com.calendartodo.app.ui.adapter.TimelineItem {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.data.model.TimeSlot slot = null;
        
        public EmptySlot(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.TimeSlot slot) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.TimeSlot getSlot() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.TimeSlot component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.ui.adapter.TimelineItem.EmptySlot copy(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.TimeSlot slot) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/calendartodo/app/ui/adapter/TimelineItem$SlotHeader;", "Lcom/calendartodo/app/ui/adapter/TimelineItem;", "slot", "Lcom/calendartodo/app/data/model/TimeSlot;", "(Lcom/calendartodo/app/data/model/TimeSlot;)V", "getSlot", "()Lcom/calendartodo/app/data/model/TimeSlot;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class SlotHeader extends com.calendartodo.app.ui.adapter.TimelineItem {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.data.model.TimeSlot slot = null;
        
        public SlotHeader(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.TimeSlot slot) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.TimeSlot getSlot() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.data.model.TimeSlot component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.calendartodo.app.ui.adapter.TimelineItem.SlotHeader copy(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.TimeSlot slot) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/calendartodo/app/ui/adapter/TimelineItem$TaskItem;", "Lcom/calendartodo/app/ui/adapter/TimelineItem;", "task", "Lcom/calendartodo/app/data/model/Task;", "(Lcom/calendartodo/app/data/model/Task;)V", "getTask", "()Lcom/calendartodo/app/data/model/Task;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class TaskItem extends com.calendartodo.app.ui.adapter.TimelineItem {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.data.model.Task task = null;
        
        public TaskItem(@org.jetbrains.annotations.NotNull()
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
        public final com.calendartodo.app.ui.adapter.TimelineItem.TaskItem copy(@org.jetbrains.annotations.NotNull()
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