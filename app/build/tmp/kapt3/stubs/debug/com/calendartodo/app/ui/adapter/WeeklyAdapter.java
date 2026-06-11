package com.calendartodo.app.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskStatus;
import com.calendartodo.app.databinding.ItemWeekDayBinding;
import java.text.SimpleDateFormat;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001fB\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0015\u001a\u00020\u00062\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J\u001c\u0010\u001c\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u001e\u001a\u00020\u0014R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/calendartodo/app/ui/adapter/WeeklyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/calendartodo/app/ui/adapter/WeeklyAdapter$WeekDayVH;", "onTaskClick", "Lkotlin/Function1;", "Lcom/calendartodo/app/data/model/Task;", "", "(Lkotlin/jvm/functions/Function1;)V", "SLOT_WINDOWS", "", "Lkotlin/Pair;", "", "dayFormat", "Ljava/text/SimpleDateFormat;", "days", "", "Lcom/calendartodo/app/ui/adapter/WeekDay;", "getItemCount", "getSlotNumberForTime", "timeMs", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submitData", "tasks", "weekStart", "WeekDayVH", "app_debug"})
public final class WeeklyAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.calendartodo.app.ui.adapter.WeeklyAdapter.WeekDayVH> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.calendartodo.app.data.model.Task, kotlin.Unit> onTaskClick = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.calendartodo.app.ui.adapter.WeekDay> days = null;
    @org.jetbrains.annotations.NotNull()
    private final java.text.SimpleDateFormat dayFormat = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> SLOT_WINDOWS = null;
    
    public WeeklyAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.calendartodo.app.data.model.Task, kotlin.Unit> onTaskClick) {
        super();
    }
    
    private final int getSlotNumberForTime(long timeMs) {
        return 0;
    }
    
    public final void submitData(@org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.model.Task> tasks, long weekStart) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.calendartodo.app.ui.adapter.WeeklyAdapter.WeekDayVH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.ui.adapter.WeeklyAdapter.WeekDayVH holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/calendartodo/app/ui/adapter/WeeklyAdapter$WeekDayVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/calendartodo/app/databinding/ItemWeekDayBinding;", "(Lcom/calendartodo/app/ui/adapter/WeeklyAdapter;Lcom/calendartodo/app/databinding/ItemWeekDayBinding;)V", "bind", "", "day", "Lcom/calendartodo/app/ui/adapter/WeekDay;", "onTaskClick", "Lkotlin/Function1;", "Lcom/calendartodo/app/data/model/Task;", "app_debug"})
    public final class WeekDayVH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.databinding.ItemWeekDayBinding b = null;
        
        public WeekDayVH(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.databinding.ItemWeekDayBinding b) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.ui.adapter.WeekDay day, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.calendartodo.app.data.model.Task, kotlin.Unit> onTaskClick) {
        }
    }
}