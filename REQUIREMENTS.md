# MyPA — Requirements

## Original Request

> It's a calendar-based to-do list management tool.
>
> Work time is between 6am and 12am.
> Split this into 3 hour window (for example 6-9am, 9-12pm, 12-3pm etc).
> First one hour is always a personal time (6-7am, 9-10am, 12-1pm, etc).
> The remaining 2 hours is a work-time (7-9am, 10-12pm, 1-3pm, etc).
>
> Tasks will be given to the tool.
> The tool has to create sub-tasks and get it approved from me.
> The tasks / subtasks will have attributes like:
> 1. Time taken to complete it (this will help the tool to place it in right slot)
> 2. Possible time slots (like weekends are not possible, only in the business hours, etc)
> 3. Depends on (helps the tool to place the order of tasks / subtasks)
> 4. Successor (again helps to place the order of tasks)
>
> Even if none of the attributes are given manually, the tool should be able to place the task
> in some applicable slots / It can be changed later OR given attributes later.
> If possible, the tool can suggest / add attributes for the subtasks by itself /
> Again need to be approved manually.
>
> Regular calendar views like daily view / weekly / monthly views.
>
> Reminders through notifications.
> Automatic rescheduling if not marked the status of the task / subtask.
> Rescheduling even if part of the task / subtask is completed.

---

## Decisions Made During Setup

| Decision | Choice | Reason |
|---|---|---|
| Platform | Android (Kotlin) | As requested |
| AI backend | Google Gemini 1.5 Flash API | Free tier (1,500 req/day), best quality |
| Minimum Android version | Android 10 (API 29) | ~85% device coverage |
| App name | **MyPA** (My Personal App) | User's choice |

---

## Technical Requirements

### 1. Time Window Structure

- **Active hours:** 7:00 AM – 12:00 AM (midnight), 17 hours/day
- **6 work slots only** (personal time removed from display):

| Slot | Time Window |
|---|---|
| Slot 1 | 7–9 AM |
| Slot 2 | 10–12 PM |
| Slot 3 | 1–3 PM |
| Slot 4 | 4–6 PM |
| Slot 5 | 7–9 PM |
| Slot 6 | 10–12 AM |

- Daily view shows Slot 1–6 (no personal/work labels)
- Weekly view shows slot number prefix (e.g., "S3: Task Name")

---

### 2. Task & Subtask Attributes

| Attribute | Type | Description |
|---|---|---|
| `title` | String | Task name |
| `description` | String | Optional details |
| `estimatedMinutes` | Int | Duration — used to find a slot with enough room |
| `priority` | Enum (LOW / MEDIUM / HIGH) | Task urgency |
| `allowedDaysOfWeek` | List\<Int\> | 1=Sun … 7=Sat; e.g. [2,3,4,5,6] = Mon–Fri only |
| `dependsOnTaskIds` | List\<Long\> | IDs of tasks that must be completed first |
| `successorTaskIds` | List\<Long\> | IDs of tasks that follow this one |
| `deadline` | Long? | Optional hard deadline (epoch ms) |
| `status` | Enum | PENDING / IN_PROGRESS / PARTIAL / COMPLETED / RESCHEDULED |
| `progressPercent` | Int | 0–100% |
| `approvalStatus` | Enum | PENDING_APPROVAL / APPROVED / REJECTED |
| `geminiSuggested` | Boolean | True if attributes were AI-generated (pending approval) |

---

### 3. AI Integration (Gemini 1.5 Flash)

- **Subtask generation:** User adds a task → Gemini breaks it into 3–7 subtasks with all attributes pre-filled → user reviews each subtask (checkbox select) → approved ones are saved and auto-scheduled
- **Attribute suggestion:** User enters just a title → Gemini suggests `estimatedMinutes`, `priority`, `allowedDaysOfWeek` → user approves or discards
- **API key:** Stored in `gradle.properties` (gitignored), injected via `BuildConfig`

---

### 4. Auto-Scheduling Logic

- **Duration-based packing:** Tasks placed sequentially within slots based on their `estimatedMinutes`. Multiple tasks can share a slot as long as their total duration fits.
  - Example: Three 40-minute tasks fit in one 2-hour slot
  - Example: Four 30-minute tasks fit in one 2-hour slot
- **Full-day blocking:** Tasks with `estimatedMinutes > 120` (longer than any single slot) are scheduled across the entire day range (7am–midnight) if they fit and no other tasks occupy that day.
  - Example: 1000-minute (16.6 hour) task blocks all slots from 7am–11:40pm
- **Exact time scheduling:** In manual mode, users can pick precise start time (HH:mm). Task end time = start + estimatedMinutes.
- **Slot overlap display:** Tasks spanning multiple slots appear in every slot they occupy (not just the slot containing their start time).
- **Default behavior:** If no attributes given, weekdays only, 60 minutes, deadline = 1 month from creation

---

### 5. Calendar Views

| View | Description | Completed Tasks Toggle |
|---|---|---|
| **Daily** | Vertical timeline showing Slot 1–6 with exact start/end times (HH:mm – HH:mm). Each slot shows tasks or "Free slot". Completed tasks shown with strikethrough + 60% opacity. | Default: **Show** (checkbox checked) |
| **Weekly** | Horizontal 7-column strip. Each column = one day. Tasks shown as chips with slot prefix (S1–S6). | Default: **Hide** (checkbox unchecked) |
| **Monthly** | 7-column grid (Sun–Sat). Task indicators (dots) per day. Tap a day to jump to daily view for that date. | Default: **Hide** (checkbox unchecked) |

**Completed Task Visual Styling:**
- Strikethrough text on task title
- 60% opacity (dimmed appearance)
- Green status bar maintained (`#4CAF50`)
- Independent toggle state per view (persisted via DataStore)

---

### 6. Notifications & Reminders

- **Pre-task reminder:** Exact alarm fires 10 minutes before a scheduled task starts
- **Rescheduled notification:** User is notified when a task is auto-moved
- **Approval notification:** User is notified when AI-generated subtasks are ready to review
- **Boot persistence:** Alarms are re-registered after device reboot via `BootReceiver`

---

### 7. Auto-Rescheduling

- **Trigger:** WorkManager periodic job runs every 1 hour
- **Condition:** Any task where `scheduledEndTime` is in the past AND `status ≠ COMPLETED`
- **Action:** Task is moved to the next available valid slot; status set to `RESCHEDULED`
- **Partial completion:** Tasks with `status = PARTIAL` (progress > 0% but < 100%) are also rescheduled

---

### 8. Completed Task Auto-Cleanup

- **Schedule:** Runs on the **1st day of every month at midnight**
- **Target:** Tasks with `status = COMPLETED` AND `completedAt < (currentDate - 4 months)`
- **Mechanism:** WorkManager `CleanupWorker` with `PeriodicWorkRequest` (~30 days interval)
- **Initial delay:** Calculated to next 1st of month from app first launch
- **Constraint:** Requires battery not low to avoid disrupting user
- **Manual trigger:** DAO method `deleteOldCompletedTasks(cutoffTimestamp)` available in `TaskRepository`

---

### 9. Tech Stack

| Component | Library / Version |
|---|---|
| Language | Kotlin 1.9.23 |
| Min SDK | API 29 (Android 10) |
| Target SDK | API 34 (Android 14) |
| Architecture | MVVM (ViewModel + LiveData + Flow + Repository) |
| Database | Room 2.6.1 |
| Preferences | DataStore 1.1.1 (typed, async, reactive) |
| Dependency Injection | Hilt 2.51.1 |
| Background work | WorkManager 2.9.0 |
| Networking | Retrofit 2.11.0 + OkHttp 4.12.0 |
| JSON | Gson 2.10.1 |
| Coroutines | Kotlinx Coroutines 1.8.1 |
| UI | Material Components, ViewBinding |
| Navigation | Bottom navigation (Daily / Weekly / Monthly) |

---

### 10. Recurring Tasks

Tasks can repeat on a schedule. Set when creating a task:

| Option | Behaviour |
|---|---|
| **Does not repeat** | One-time task (default) |
| **Daily** | New instance every day |
| **Weekly** | New instance every week |
| **Monthly** | New instance every month (your use case: monthly review etc.) |
| **Custom interval** | Every N days — user specifies N |

- Optional **end date** — recurrence stops on that date; if not set, instances are generated 1 year ahead
- Each instance is **independent** — completing one does not affect others
- All instances are auto-scheduled into the next available matching slot
- Instances are linked by `recurrenceParentId` for easy lookup

---

### 11. Project Structure

```
app/src/main/java/com/calendartodo/app/
├── CalendarTodoApp.kt          — Hilt app entry, WorkManager init (schedules both workers)
├── data/
│   ├── datastore/              — SettingsDataStore (show/hide completed preferences)
│   ├── db/                     — Room database, DAO, type converters
│   ├── model/                  — Task entity, enums, TimeSlotEngine
│   ├── remote/                 — Gemini API service + repository (Retrofit)
│   └── repository/             — TaskRepository (scheduling, CRUD, cleanup)
├── di/                         — Hilt AppModule (DB, Retrofit, DAO, DataStore bindings)
├── notifications/              — AlarmScheduler, NotificationHelper, AlarmReceiver, BootReceiver
├── ui/
│   ├── MainActivity.kt         — Bottom nav host
│   ├── adapter/                — 6 RecyclerView adapters (DailyTimeline, Weekly, Monthly, etc.)
│   ├── approval/               — ApprovalActivity (pending subtask reviews)
│   ├── calendar/               # DailyFragment, WeeklyFragment, MonthlyFragment (all with show/hide toggle)
│   └── task/                   # TaskViewModel (DataStore + Flow filtering), AddTaskActivity, TaskDetailActivity
└── workers/
    ├── CleanupWorker.kt        — Monthly cleanup of 4+ month old completed tasks
    └── RescheduleWorker.kt     — Hourly WorkManager job for overdue tasks
```
