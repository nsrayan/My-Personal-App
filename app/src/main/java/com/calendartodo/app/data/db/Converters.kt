package com.calendartodo.app.data.db

import androidx.room.TypeConverter
import com.calendartodo.app.data.model.ApprovalStatus
import com.calendartodo.app.data.model.Priority
import com.calendartodo.app.data.model.RecurrenceType
import com.calendartodo.app.data.model.TaskStatus
import com.calendartodo.app.data.model.TaskType
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    @TypeConverter fun fromLongList(value: List<Long>): String = gson.toJson(value)
    @TypeConverter fun toLongList(value: String): List<Long> {
        val type = object : TypeToken<List<Long>>() {}.type
        return gson.fromJson(value, type) ?: emptyList()
    }

    @TypeConverter fun fromStringList(value: List<String>): String = gson.toJson(value)
    @TypeConverter fun toStringList(value: String): List<String> {
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, type) ?: emptyList()
    }

    @TypeConverter fun fromIntList(value: List<Int>): String = gson.toJson(value)
    @TypeConverter fun toIntList(value: String): List<Int> {
        val type = object : TypeToken<List<Int>>() {}.type
        return gson.fromJson(value, type) ?: emptyList()
    }

    @TypeConverter fun fromTaskStatus(v: TaskStatus): String = v.name
    @TypeConverter fun toTaskStatus(v: String): TaskStatus = TaskStatus.valueOf(v)

    @TypeConverter fun fromTaskType(v: TaskType): String = v.name
    @TypeConverter fun toTaskType(v: String): TaskType = TaskType.valueOf(v)

    @TypeConverter fun fromPriority(v: Priority): String = v.name
    @TypeConverter fun toPriority(v: String): Priority = Priority.valueOf(v)

    @TypeConverter fun fromApprovalStatus(v: ApprovalStatus): String = v.name
    @TypeConverter fun toApprovalStatus(v: String): ApprovalStatus = ApprovalStatus.valueOf(v)

    @TypeConverter fun fromRecurrenceType(v: RecurrenceType): String = v.name
    @TypeConverter fun toRecurrenceType(v: String): RecurrenceType = RecurrenceType.valueOf(v)
}
