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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001a\u001b\u001cB\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0016J\"\u0010\u0015\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/calendartodo/app/ui/adapter/DailyTimelineAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onTaskClick", "Lkotlin/Function1;", "Lcom/calendartodo/app/data/model/Task;", "", "(Lkotlin/jvm/functions/Function1;)V", "items", "", "Lcom/calendartodo/app/ui/adapter/TimelineItem;", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submitData", "slots", "", "Lcom/calendartodo/app/data/model/TimeSlot;", "tasks", "EmptySlotVH", "SlotHeaderVH", "TaskCardVH", "app_debug"})
public final class DailyTimelineAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<androidx.recyclerview.widget.RecyclerView.ViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.calendartodo.app.data.model.Task, kotlin.Unit> onTaskClick = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.calendartodo.app.ui.adapter.TimelineItem> items = null;
    
    public DailyTimelineAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.calendartodo.app.data.model.Task, kotlin.Unit> onTaskClick) {
        super();
    }
    
    public final void submitData(@org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.model.TimeSlot> slots, @org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.model.Task> tasks) {
    }
    
    @java.lang.Override()
    public int getItemViewType(int position) {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/calendartodo/app/ui/adapter/DailyTimelineAdapter$EmptySlotVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/calendartodo/app/ui/adapter/DailyTimelineAdapter;Landroid/view/View;)V", "app_debug"})
    public final class EmptySlotVH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        
        public EmptySlotVH(@org.jetbrains.annotations.NotNull()
        android.view.View view) {
            super(null);
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/calendartodo/app/ui/adapter/DailyTimelineAdapter$SlotHeaderVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/calendartodo/app/databinding/ItemSlotHeaderBinding;", "(Lcom/calendartodo/app/ui/adapter/DailyTimelineAdapter;Lcom/calendartodo/app/databinding/ItemSlotHeaderBinding;)V", "bind", "", "slot", "Lcom/calendartodo/app/data/model/TimeSlot;", "app_debug"})
    public final class SlotHeaderVH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.databinding.ItemSlotHeaderBinding b = null;
        
        public SlotHeaderVH(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.databinding.ItemSlotHeaderBinding b) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.TimeSlot slot) {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/calendartodo/app/ui/adapter/DailyTimelineAdapter$TaskCardVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/calendartodo/app/databinding/ItemTaskCardBinding;", "(Lcom/calendartodo/app/ui/adapter/DailyTimelineAdapter;Lcom/calendartodo/app/databinding/ItemTaskCardBinding;)V", "bind", "", "task", "Lcom/calendartodo/app/data/model/Task;", "onClick", "Lkotlin/Function1;", "app_debug"})
    public final class TaskCardVH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.databinding.ItemTaskCardBinding b = null;
        
        public TaskCardVH(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.databinding.ItemTaskCardBinding b) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.calendartodo.app.data.model.Task, kotlin.Unit> onClick) {
        }
    }
}