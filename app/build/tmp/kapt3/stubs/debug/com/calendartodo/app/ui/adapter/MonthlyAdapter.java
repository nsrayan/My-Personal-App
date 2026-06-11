package com.calendartodo.app.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.databinding.ItemMonthDayBinding;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB-\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0010\tJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u001c\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\u001c\u0010\u0016\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010\u0019\u001a\u00020\u0005R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/calendartodo/app/ui/adapter/MonthlyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/calendartodo/app/ui/adapter/MonthlyAdapter$MonthDayVH;", "onDayClick", "Lkotlin/Function1;", "", "", "onTaskClick", "Lcom/calendartodo/app/data/model/Task;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "days", "", "Lcom/calendartodo/app/ui/adapter/MonthDay;", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submitData", "tasks", "", "selectedDateMs", "MonthDayVH", "app_debug"})
public final class MonthlyAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.calendartodo.app.ui.adapter.MonthlyAdapter.MonthDayVH> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> onDayClick = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.calendartodo.app.data.model.Task, kotlin.Unit> onTaskClick = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.calendartodo.app.ui.adapter.MonthDay> days = null;
    
    public MonthlyAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onDayClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.calendartodo.app.data.model.Task, kotlin.Unit> onTaskClick) {
        super();
    }
    
    public final void submitData(@org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.model.Task> tasks, long selectedDateMs) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.calendartodo.app.ui.adapter.MonthlyAdapter.MonthDayVH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.ui.adapter.MonthlyAdapter.MonthDayVH holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/calendartodo/app/ui/adapter/MonthlyAdapter$MonthDayVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/calendartodo/app/databinding/ItemMonthDayBinding;", "(Lcom/calendartodo/app/ui/adapter/MonthlyAdapter;Lcom/calendartodo/app/databinding/ItemMonthDayBinding;)V", "bind", "", "day", "Lcom/calendartodo/app/ui/adapter/MonthDay;", "app_debug"})
    public final class MonthDayVH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.calendartodo.app.databinding.ItemMonthDayBinding b = null;
        
        public MonthDayVH(@org.jetbrains.annotations.NotNull()
        com.calendartodo.app.databinding.ItemMonthDayBinding b) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.Nullable()
        com.calendartodo.app.ui.adapter.MonthDay day) {
        }
    }
}