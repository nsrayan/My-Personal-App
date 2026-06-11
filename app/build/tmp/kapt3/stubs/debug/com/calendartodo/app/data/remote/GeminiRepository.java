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

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/calendartodo/app/data/remote/GeminiRepository;", "", "api", "Lcom/calendartodo/app/data/remote/GeminiApiService;", "(Lcom/calendartodo/app/data/remote/GeminiApiService;)V", "gson", "Lcom/google/gson/Gson;", "buildAttributePrompt", "", "task", "Lcom/calendartodo/app/data/model/Task;", "buildSubTaskPrompt", "generateSubTasks", "Lcom/calendartodo/app/data/remote/GeminiResult;", "", "Lcom/calendartodo/app/data/remote/SubTaskSuggestion;", "(Lcom/calendartodo/app/data/model/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseAttributeResponse", "text", "parseSubTaskResponse", "suggestAttributes", "app_debug"})
public final class GeminiRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.calendartodo.app.data.remote.GeminiApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    
    @javax.inject.Inject()
    public GeminiRepository(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.remote.GeminiApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generateSubTasks(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.calendartodo.app.data.remote.GeminiResult<? extends java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object suggestAttributes(@org.jetbrains.annotations.NotNull()
    com.calendartodo.app.data.model.Task task, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.calendartodo.app.data.remote.GeminiResult<com.calendartodo.app.data.model.Task>> $completion) {
        return null;
    }
    
    private final java.lang.String buildSubTaskPrompt(com.calendartodo.app.data.model.Task task) {
        return null;
    }
    
    private final java.lang.String buildAttributePrompt(com.calendartodo.app.data.model.Task task) {
        return null;
    }
    
    private final com.calendartodo.app.data.remote.GeminiResult<java.util.List<com.calendartodo.app.data.remote.SubTaskSuggestion>> parseSubTaskResponse(java.lang.String text) {
        return null;
    }
    
    private final com.calendartodo.app.data.remote.GeminiResult<com.calendartodo.app.data.model.Task> parseAttributeResponse(com.calendartodo.app.data.model.Task task, java.lang.String text) {
        return null;
    }
}