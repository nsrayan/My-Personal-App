package com.calendartodo.app.data.remote

import com.calendartodo.app.BuildConfig
import com.calendartodo.app.data.model.Priority
import com.calendartodo.app.data.model.Task
import com.calendartodo.app.data.model.TaskType
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import javax.inject.Inject
import javax.inject.Singleton

data class SubTaskSuggestion(
    val title: String,
    val description: String,
    val estimatedMinutes: Int,
    val priority: Priority,
    val taskType: TaskType,
    val allowedDaysOfWeek: List<Int>,
    val allowedSlotTypes: List<String>,
    val dependsOnIndex: List<Int>,
    val successorIndex: List<Int>
)

sealed class GeminiResult<out T> {
    data class Success<T>(val data: T) : GeminiResult<T>()
    data class Error(val message: String) : GeminiResult<Nothing>()
}

@Singleton
class GeminiRepository @Inject constructor(private val api: GeminiApiService) {
    private val gson = Gson()

    suspend fun generateSubTasks(task: Task): GeminiResult<List<SubTaskSuggestion>> {
        if (BuildConfig.GEMINI_API_KEY.isBlank() || BuildConfig.GEMINI_API_KEY == "YOUR_GEMINI_API_KEY_HERE") {
            return GeminiResult.Error("Gemini API key not configured. Please add your key to gradle.properties.")
        }
        return try {
            val prompt = buildSubTaskPrompt(task)
            val response = api.generateContent(
                apiKey = BuildConfig.GEMINI_API_KEY,
                request = GeminiRequest(
                    contents = listOf(GeminiContent(parts = listOf(GeminiPart(prompt))))
                )
            )
            val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: return GeminiResult.Error("Empty response from Gemini")
            parseSubTaskResponse(text)
        } catch (e: Exception) {
            GeminiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun suggestAttributes(task: Task): GeminiResult<Task> {
        if (BuildConfig.GEMINI_API_KEY.isBlank() || BuildConfig.GEMINI_API_KEY == "YOUR_GEMINI_API_KEY_HERE") {
            return GeminiResult.Error("Gemini API key not configured.")
        }
        return try {
            val prompt = buildAttributePrompt(task)
            val response = api.generateContent(
                apiKey = BuildConfig.GEMINI_API_KEY,
                request = GeminiRequest(
                    contents = listOf(GeminiContent(parts = listOf(GeminiPart(prompt))))
                )
            )
            val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: return GeminiResult.Error("Empty response from Gemini")
            parseAttributeResponse(task, text)
        } catch (e: Exception) {
            GeminiResult.Error(e.message ?: "Unknown error")
        }
    }

    private fun buildSubTaskPrompt(task: Task): String {
        return """
You are a task management assistant. Break down this task into actionable subtasks.

Task Title: ${task.title}
Task Description: ${task.description}
Estimated Total Time: ${task.estimatedMinutes} minutes
Task Type: ${task.taskType}
Priority: ${task.priority}

Return ONLY a valid JSON array of subtasks. Each subtask must have these exact fields:
{
  "title": "string",
  "description": "string",
  "estimatedMinutes": number,
  "priority": "LOW|MEDIUM|HIGH",
  "taskType": "WORK|PERSONAL",
  "allowedDaysOfWeek": [1,2,3,4,5] (1=Sunday, 7=Saturday; use [1,2,3,4,5,6,7] for any day),
  "allowedSlotTypes": ["WORK"|"PERSONAL"],
  "dependsOnIndex": [] (indices of subtasks this depends on),
  "successorIndex": [] (indices of subtasks that follow this one)
}

Rules:
- Create 3-7 meaningful subtasks
- Each subtask should take 15-120 minutes
- Set realistic dependencies
- Return ONLY the JSON array, no explanation
""".trimIndent()
    }

    private fun buildAttributePrompt(task: Task): String {
        return """
You are a task management assistant. Suggest optimal scheduling attributes for this task.

Task Title: ${task.title}
Description: ${task.description}

Return ONLY a valid JSON object with these exact fields:
{
  "estimatedMinutes": number (15-480),
  "priority": "LOW|MEDIUM|HIGH",
  "taskType": "WORK|PERSONAL",
  "allowedDaysOfWeek": [array of day numbers, 1=Sunday, 7=Saturday],
  "allowedSlotTypes": ["WORK" and/or "PERSONAL"]
}

Return ONLY the JSON object, no explanation.
""".trimIndent()
    }

    private fun parseSubTaskResponse(text: String): GeminiResult<List<SubTaskSuggestion>> {
        return try {
            val cleaned = text.trim()
                .removePrefix("```json").removePrefix("```")
                .removeSuffix("```").trim()
            val array = gson.fromJson(cleaned, JsonArray::class.java)
            val suggestions = mutableListOf<SubTaskSuggestion>()
            array.forEach { element ->
                val obj = element.asJsonObject
                suggestions.add(
                    SubTaskSuggestion(
                        title = obj.get("title")?.asString ?: "",
                        description = obj.get("description")?.asString ?: "",
                        estimatedMinutes = obj.get("estimatedMinutes")?.asInt ?: 30,
                        priority = runCatching { Priority.valueOf(obj.get("priority")?.asString ?: "MEDIUM") }.getOrDefault(Priority.MEDIUM),
                        taskType = runCatching { TaskType.valueOf(obj.get("taskType")?.asString ?: "WORK") }.getOrDefault(TaskType.WORK),
                        allowedDaysOfWeek = obj.get("allowedDaysOfWeek")?.asJsonArray?.map { it.asInt } ?: listOf(2, 3, 4, 5, 6),
                        allowedSlotTypes = obj.get("allowedSlotTypes")?.asJsonArray?.map { it.asString } ?: listOf("WORK"),
                        dependsOnIndex = obj.get("dependsOnIndex")?.asJsonArray?.map { it.asInt } ?: emptyList(),
                        successorIndex = obj.get("successorIndex")?.asJsonArray?.map { it.asInt } ?: emptyList()
                    )
                )
            }
            GeminiResult.Success(suggestions)
        } catch (e: Exception) {
            GeminiResult.Error("Failed to parse subtask response: ${e.message}")
        }
    }

    private fun parseAttributeResponse(task: Task, text: String): GeminiResult<Task> {
        return try {
            val cleaned = text.trim()
                .removePrefix("```json").removePrefix("```")
                .removeSuffix("```").trim()
            val obj = gson.fromJson(cleaned, JsonObject::class.java)
            val updated = task.copy(
                estimatedMinutes = obj.get("estimatedMinutes")?.asInt ?: task.estimatedMinutes,
                priority = runCatching { Priority.valueOf(obj.get("priority")?.asString ?: task.priority.name) }.getOrDefault(task.priority),
                taskType = runCatching { TaskType.valueOf(obj.get("taskType")?.asString ?: task.taskType.name) }.getOrDefault(task.taskType),
                allowedDaysOfWeek = obj.get("allowedDaysOfWeek")?.asJsonArray?.map { it.asInt } ?: task.allowedDaysOfWeek,
                allowedSlotTypes = obj.get("allowedSlotTypes")?.asJsonArray?.map { it.asString } ?: task.allowedSlotTypes,
                geminiSuggested = true
            )
            GeminiResult.Success(updated)
        } catch (e: Exception) {
            GeminiResult.Error("Failed to parse attribute response: ${e.message}")
        }
    }
}
