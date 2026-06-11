package com.calendartodo.app.ui.task;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.calendartodo.app.data.model.Priority;
import com.calendartodo.app.data.model.RecurrenceType;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskStatus;
import com.calendartodo.app.data.model.TaskType;
import com.calendartodo.app.data.remote.SubTaskSuggestion;
import com.calendartodo.app.databinding.ActivityAddTaskBinding;
import com.calendartodo.app.databinding.DialogSubtaskApprovalBinding;
import com.calendartodo.app.ui.adapter.SubTaskApprovalAdapter;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.*;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\b\u0010\u001d\u001a\u00020\u0006H\u0002J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\fH\u0002J\u0012\u0010!\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\b\u0010$\u001a\u00020\nH\u0016J\b\u0010%\u001a\u00020\u001bH\u0002J\b\u0010&\u001a\u00020\u001bH\u0002J\b\u0010\'\u001a\u00020\u001bH\u0002J\b\u0010(\u001a\u00020\u001bH\u0002J\b\u0010)\u001a\u00020\u001bH\u0002J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0006H\u0002J\u001e\u0010,\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\u0016\u00100\u001a\u00020\u001b2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002010.H\u0002J\b\u00102\u001a\u00020\u001bH\u0002J\b\u00103\u001a\u00020\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u0013\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017\u00a8\u00064"}, d2 = {"Lcom/calendartodo/app/ui/task/AddTaskActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/calendartodo/app/databinding/ActivityAddTaskBinding;", "currentTask", "Lcom/calendartodo/app/data/model/Task;", "dateFormat", "Ljava/text/SimpleDateFormat;", "isEditMode", "", "selectedDeadlineDate", "", "Ljava/lang/Long;", "selectedManualScheduleDate", "selectedManualStartHour", "", "selectedManualStartMinute", "selectedRecurrenceEndDate", "timeFormat", "viewModel", "Lcom/calendartodo/app/ui/task/TaskViewModel;", "getViewModel", "()Lcom/calendartodo/app/ui/task/TaskViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "applyAttributeSuggestion", "", "task", "buildTaskFromForm", "createManualScheduledTask", "loadTaskForEditing", "taskId", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "setupAutoSchedule", "setupChips", "setupObservers", "setupRecurrence", "setupSpinners", "showAttributeApprovalDialog", "suggestedTask", "showScheduleErrorDialog", "suggestions", "", "Lcom/calendartodo/app/data/repository/SlotSuggestion;", "showSubTaskApprovalDialog", "Lcom/calendartodo/app/data/remote/SubTaskSuggestion;", "updateRecurrenceSummary", "updateStartTimeDisplay", "app_debug"})
public final class AddTaskActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.calendartodo.app.databinding.ActivityAddTaskBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private com.calendartodo.app.data.model.Task currentTask;
    private boolean isEditMode = false;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long selectedRecurrenceEndDate;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long selectedDeadlineDate;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long selectedManualScheduleDate;
    private int selectedManualStartHour = 10;
    private int selectedManualStartMinute = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.text.SimpleDateFormat dateFormat = null;
    @org.jetbrains.annotations.NotNull()
    private final java.text.SimpleDateFormat timeFormat = null;
    
    public AddTaskActivity() {
        super();
    }
    
    private final com.calendartodo.app.ui.task.TaskViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadTaskForEditing(long taskId) {
    }
    
    private final void setupSpinners() {
    }
    
    private final void setupRecurrence() {
    }
    
    private final void updateRecurrenceSummary() {
    }
    
    private final void setupChips() {
    }
    
    private final void setupAutoSchedule() {
    }
    
    private final void setupObservers() {
    }
    
    private final void showSubTaskApprovalDialog(java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion> suggestions) {
    }
    
    private final void showAttributeApprovalDialog(com.calendartodo.app.data.model.Task suggestedTask) {
    }
    
    private final void applyAttributeSuggestion(com.calendartodo.app.data.model.Task task) {
    }
    
    private final com.calendartodo.app.data.model.Task buildTaskFromForm() {
        return null;
    }
    
    private final void updateStartTimeDisplay() {
    }
    
    private final com.calendartodo.app.data.model.Task createManualScheduledTask(com.calendartodo.app.data.model.Task task) {
        return null;
    }
    
    private final void showScheduleErrorDialog(com.calendartodo.app.data.model.Task task, java.util.List<com.calendartodo.app.data.repository.SlotSuggestion> suggestions) {
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
}