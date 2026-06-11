# MyPA — My Personal App

An Android calendar-based to-do list management app with AI-powered task breakdown.

## Features

### Time Slots & Scheduling
- **6 Work Slots** from 7am–12am (midnight), labeled as Slot 1–6:
  - Slot 1: 7–9 AM | Slot 2: 10–12 PM | Slot 3: 1–3 PM
  - Slot 4: 4–6 PM | Slot 5: 7–9 PM | Slot 6: 10–12 AM
- **Duration-based scheduling** — tasks packed sequentially by duration (e.g., 3×40min tasks fit in one 2-hour slot)
- **Full-day blocking** — tasks >120 min (like 1000-min blockers) span all slots on a day
- **Exact time scheduling** — manual mode lets you pick precise start time (HH:mm) for any task
- **Auto-scheduling** — tasks placed in the next available slot matching their constraints
- **Hard deadline** — Each task has a deadline date (defaults to 1 month from creation)
- **Dependency chains** — `dependsOn` and `successor` ordering respected during scheduling

### AI Features
- **AI subtask generation** via Gemini 1.5 Flash — enter a task, get subtasks to approve
- **AI attribute suggestion** — Gemini suggests estimated time, priority, allowed days

### Calendar Views
- **Daily view** — Vertical timeline showing Slot 1–6 with exact times (HH:mm – HH:mm)
- **Weekly view** — Horizontal 7-column strip with slot number prefix (S1–S6)
- **Monthly view** — 7-column grid (Sun–Sat) with task indicators, tap any day → daily view

### Completed Task Management
- **Show/hide toggle** — Each view has independent toggle checkbox:
  - Daily: **Show** completed (with strikethrough + 60% opacity)
  - Weekly/Monthly: **Hide** completed by default
- **Visual distinction** — Completed tasks have strikethrough text, dimmed appearance, green status bar
- **Auto-cleanup** — WorkManager deletes completed tasks older than 4 months on the 1st of each month

### Task Editing
- **Edit tasks** — Modify task details after creation
- **Manual reschedule** — Toggle between auto-scheduling and exact date/time placement
- **Progress tracking** — 0/25/50/75/100% progress per task/subtask

### Notifications & Automation
- **Notifications** — 10-minute pre-task reminders via exact alarms
- **Auto-rescheduling** — overdue incomplete tasks moved to the next valid slot (hourly via WorkManager)
- **Boot persistence** — Alarms re-registered after device reboot

## Setup

### 1. Get a Free Gemini API Key
1. Go to [aistudio.google.com](https://aistudio.google.com)
2. Sign in with your Google account
3. Click **Get API key** → **Create API key**
4. Copy the key

### 2. Add Your API Key
Open `gradle.properties` and replace the placeholder:
```properties
GEMINI_API_KEY=YOUR_ACTUAL_KEY_HERE
```

> **Security:** `gradle.properties` is in `.gitignore`. Never commit your key.

### 3. Build & Run
1. Open the project in **Android Studio Hedgehog or later**
2. Let Gradle sync complete
3. Connect an Android 10+ device or start an emulator
4. Click **Run**

## Project Structure

```
app/src/main/java/com/calendartodo/app/
├── CalendarTodoApp.kt          # Hilt app, WorkManager init
├── data/
│   ├── db/                     # Room database, DAO, type converters
│   ├── model/                  # Task entity, TimeSlotEngine
│   ├── remote/                 # Gemini API (Retrofit)
│   └── repository/             # TaskRepository with scheduling logic
├── di/                         # Hilt AppModule
├── notifications/              # AlarmScheduler, NotificationHelper, receivers
├── ui/
│   ├── MainActivity.kt
│   ├── adapter/                # RecyclerView adapters
│   ├── approval/               # ApprovalActivity
│   ├── calendar/               # DailyFragment (Slot 1–6), WeeklyFragment (with slot #), MonthlyFragment (tap to daily)
│   └── task/                   # TaskViewModel, AddTaskActivity (add/edit), TaskDetailActivity (view/edit)
└── workers/                    # RescheduleWorker (WorkManager)
```

## Task Attributes

| Attribute | Description |
|---|---|
| `estimatedMinutes` | How long the task takes; used to pick a slot with enough room |
| `allowedDaysOfWeek` | Days the task can be scheduled (1=Sun … 7=Sat) |
| `dependsOnTaskIds` | IDs of tasks that must precede this one |
| `successorTaskIds` | IDs of tasks that follow this one |
| `deadline` | Hard deadline (defaults to 1 month from creation) |
| `taskType` | Always `WORK` (simplified) |
| `allowedSlotTypes` | Always `["WORK"]` (simplified) |

## Auto-Reschedule Logic

WorkManager runs every hour. Any task that:
- Has a `scheduledEndTime` in the past **and**
- Is not marked `COMPLETED`

…is moved to the next available slot matching its constraints.
