package com.calendartodo.app.ui.task;

import androidx.lifecycle.*;
import com.calendartodo.app.data.datastore.SettingsDataStore;
import com.calendartodo.app.data.model.*;
import com.calendartodo.app.data.remote.GeminiRepository;
import com.calendartodo.app.data.remote.GeminiResult;
import com.calendartodo.app.data.remote.SubTaskSuggestion;
import com.calendartodo.app.data.repository.TaskRepository;
import com.calendartodo.app.notifications.AlarmScheduler;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u0010J\u001c\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u000e2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u001c\u0010;\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u000e2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u000e\u0010<\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u0014J\u000e\u0010>\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u000eJ$\u0010?\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u000e2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0082@\u00a2\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u000eJ\u001a\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u001c2\u0006\u0010C\u001a\u00020\u0014J\u0016\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001c2\u0006\u0010=\u001a\u00020\u0014J\u0006\u0010E\u001a\u00020\u001aJ\u0006\u0010F\u001a\u00020\u001aJ\u000e\u0010G\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u0014J\u0006\u0010H\u001a\u00020\u001aJ\u0006\u0010I\u001a\u00020\u001aJ\u0006\u0010J\u001a\u00020\u001aJ\u0006\u0010K\u001a\u00020\u001aJ\u000e\u0010L\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020\u0014J\u000e\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u0010J\u000e\u0010P\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u0010J\u000e\u0010Q\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u0010J\u000e\u0010R\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u000eJ\u0016\u0010S\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u00142\u0006\u0010T\u001a\u00020UJ\u000e\u0010V\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u000eJ\u0016\u0010W\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u00142\u0006\u0010X\u001a\u00020YR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\r0\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\r0\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u001d\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\r0\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u001d\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u001d\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001e\u00a8\u0006Z"}, d2 = {"Lcom/calendartodo/app/ui/task/TaskViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/calendartodo/app/data/repository/TaskRepository;", "geminiRepository", "Lcom/calendartodo/app/data/remote/GeminiRepository;", "alarmScheduler", "Lcom/calendartodo/app/notifications/AlarmScheduler;", "settingsDataStore", "Lcom/calendartodo/app/data/datastore/SettingsDataStore;", "(Lcom/calendartodo/app/data/repository/TaskRepository;Lcom/calendartodo/app/data/remote/GeminiRepository;Lcom/calendartodo/app/notifications/AlarmScheduler;Lcom/calendartodo/app/data/datastore/SettingsDataStore;)V", "_attributeSuggestion", "Landroidx/lifecycle/MutableLiveData;", "Lcom/calendartodo/app/ui/task/UiState;", "Lcom/calendartodo/app/data/model/Task;", "_navigateToDaily", "", "_scheduleError", "Lcom/calendartodo/app/data/repository/ScheduleResult;", "_selectedDate", "", "kotlin.jvm.PlatformType", "_subTaskSuggestions", "", "Lcom/calendartodo/app/data/remote/SubTaskSuggestion;", "_taskActionState", "", "allTasks", "Landroidx/lifecycle/LiveData;", "getAllTasks", "()Landroidx/lifecycle/LiveData;", "attributeSuggestion", "getAttributeSuggestion", "navigateToDaily", "getNavigateToDaily", "parentTasks", "getParentTasks", "pendingApprovalTasks", "getPendingApprovalTasks", "scheduleError", "getScheduleError", "selectedDate", "getSelectedDate", "subTaskSuggestions", "getSubTaskSuggestions", "taskActionState", "getTaskActionState", "tasksForSelectedDay", "getTasksForSelectedDay", "tasksForSelectedMonth", "getTasksForSelectedMonth", "tasksForSelectedWeek", "getTasksForSelectedWeek", "addTask", "task", "generateSubTasks", "addTaskWithSubTasks", "parentTask", "suggestions", "approveSubTasks", "approveTask", "taskId", "deleteTask", "doApproveSubTasks", "(Lcom/calendartodo/app/data/model/Task;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateSubTasksForTask", "getSubTasksForTask", "parentId", "getTaskById", "navigateToDailyView", "onNavigationHandled", "rejectTask", "resetActionState", "resetAttributeState", "resetScheduleError", "resetSubTaskState", "selectDate", "dateMs", "setShowCompletedDaily", "show", "setShowCompletedMonthly", "setShowCompletedWeekly", "suggestAttributesForTask", "updateProgress", "progress", "", "updateTask", "updateTaskStatus", "status", "Lcom/calendartodo/app/data/model/TaskStatus;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class TaskViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.repository.TaskRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.remote.GeminiRepository geminiRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.notifications.AlarmScheduler alarmScheduler = null;
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.datastore.SettingsDataStore settingsDataStore = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> allTasks = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> parentTasks = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> pendingApprovalTasks = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Long> _selectedDate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Long> selectedDate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> tasksForSelectedDay = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> tasksForSelectedWeek = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> tasksForSelectedMonth = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.calendartodo.app.ui.task.UiState<java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion>>> _subTaskSuggestions = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion>>> subTaskSuggestions = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.calendartodo.app.ui.task.UiState<com.calendartodo.app.data.model.Task>> _attributeSuggestion = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<com.calendartodo.app.data.model.Task>> attributeSuggestion = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.calendartodo.app.ui.task.UiState<kotlin.Unit>> _taskActionState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<kotlin.Unit>> taskActionState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.calendartodo.app.ui.task.UiState<com.calendartodo.app.data.repository.ScheduleResult>> _scheduleError = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<com.calendartodo.app.data.repository.ScheduleResult>> scheduleError = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _navigateToDaily = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> navigateToDaily = null;
    
    @javax.inject.Inject()
    public TaskViewModel(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.repository.TaskRepository repository, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.remote.GeminiRepository geminiRepository, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.notifications.AlarmScheduler alarmScheduler, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.datastore.SettingsDataStore settingsDataStore) {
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
    public final androidx.lifecycle.LiveData<java.lang.Long> getSelectedDate() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForSelectedDay() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForSelectedWeek() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getTasksForSelectedMonth() {
        return null;
    }
    
    public final void setShowCompletedDaily(boolean show) {
    }
    
    public final void setShowCompletedWeekly(boolean show) {
    }
    
    public final void setShowCompletedMonthly(boolean show) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion>>> getSubTaskSuggestions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<com.calendartodo.app.data.model.Task>> getAttributeSuggestion() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<kotlin.Unit>> getTaskActionState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.calendartodo.app.ui.task.UiState<com.calendartodo.app.data.repository.ScheduleResult>> getScheduleError() {
        return null;
    }
    
    public final void resetScheduleError() {
    }
    
    public final void selectDate(long dateMs) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getNavigateToDaily() {
        return null;
    }
    
    public final void navigateToDailyView() {
    }
    
    public final void onNavigationHandled() {
    }
    
    public final void addTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, boolean generateSubTasks) {
    }
    
    public final void generateSubTasksForTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task) {
    }
    
    public final void suggestAttributesForTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task) {
    }
    
    public final void addTaskWithSubTasks(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task parentTask, @org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion> suggestions) {
    }
    
    public final void approveSubTasks(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task parentTask, @org.jetbrains.annotations.NotNull()
    java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion> suggestions) {
    }
    
    private final java.lang.Object doApproveSubTasks(com.calendartodo.app.data.model.Task parentTask, java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion> suggestions, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void approveTask(long taskId) {
    }
    
    public final void rejectTask(long taskId) {
    }
    
    public final void updateTaskStatus(long taskId, @org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.TaskStatus status) {
    }
    
    public final void updateProgress(long taskId, int progress) {
    }
    
    public final void deleteTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.calendartodo.app.data.model.Task>> getSubTasksForTask(long parentId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.calendartodo.app.data.model.Task> getTaskById(long taskId) {
        return null;
    }
    
    public final void updateTask(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task) {
    }
    
    public final void resetSubTaskState() {
    }
    
    public final void resetAttributeState() {
    }
    
    public final void resetActionState() {
    }
}