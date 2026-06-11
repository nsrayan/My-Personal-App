package com.calendartodo.app.data.model;

import java.util.Calendar;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J.\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J(\u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J \u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0014H\u0002\u00a8\u0006\u001a"}, d2 = {"Lcom/calendartodo/app/data/model/RecurrenceEngine;", "", "()V", "describeRecurrence", "", "task", "Lcom/calendartodo/app/data/model/Task;", "generateDailyInstances", "", "template", "parentId", "", "endDate", "todayStart", "generateInstances", "generateMonthlyInstances", "generateWeeklyInstances", "makeInstance", "targetDate", "index", "", "nextOccurrence", "fromMs", "type", "Lcom/calendartodo/app/data/model/RecurrenceType;", "interval", "app_debug"})
public final class RecurrenceEngine {
    @org.jetbrains.annotations.NotNull()
    public static final com.calendartodo.app.data.model.RecurrenceEngine INSTANCE = null;
    
    private RecurrenceEngine() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.calendartodo.app.data.model.Task> generateInstances(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task template, long parentId) {
        return null;
    }
    
    private final java.util.List<com.calendartodo.app.data.model.Task> generateDailyInstances(com.calendartodo.app.data.model.Task template, long parentId, long endDate, long todayStart) {
        return null;
    }
    
    private final java.util.List<com.calendartodo.app.data.model.Task> generateWeeklyInstances(com.calendartodo.app.data.model.Task template, long parentId, long endDate, long todayStart) {
        return null;
    }
    
    private final java.util.List<com.calendartodo.app.data.model.Task> generateMonthlyInstances(com.calendartodo.app.data.model.Task template, long parentId, long endDate, long todayStart) {
        return null;
    }
    
    private final com.calendartodo.app.data.model.Task makeInstance(com.calendartodo.app.data.model.Task template, long parentId, long targetDate, int index) {
        return null;
    }
    
    private final long nextOccurrence(long fromMs, com.calendartodo.app.data.model.RecurrenceType type, int interval) {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String describeRecurrence(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task) {
        return null;
    }
}