package com.calendartodo.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.calendartodo.app.data.model.ApprovalStatus;
import com.calendartodo.app.data.model.Priority;
import com.calendartodo.app.data.model.RecurrenceType;
import com.calendartodo.app.data.model.Task;
import com.calendartodo.app.data.model.TaskStatus;
import com.calendartodo.app.data.model.TaskType;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TaskDao_Impl implements TaskDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Task> __insertionAdapterOfTask;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Task> __deletionAdapterOfTask;

  private final EntityDeletionOrUpdateAdapter<Task> __updateAdapterOfTask;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTaskStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTaskProgress;

  private final SharedSQLiteStatement __preparedStmtOfRescheduleTask;

  private final SharedSQLiteStatement __preparedStmtOfUpdateApprovalStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteTaskById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldCompletedTasks;

  public TaskDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTask = new EntityInsertionAdapter<Task>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `tasks` (`id`,`title`,`description`,`estimatedMinutes`,`priority`,`taskType`,`status`,`allowedDaysOfWeek`,`allowedSlotTypes`,`dependsOnTaskIds`,`successorTaskIds`,`scheduledStartTime`,`scheduledEndTime`,`deadline`,`completedAt`,`progressPercent`,`createdAt`,`parentTaskId`,`isSubTask`,`approvalStatus`,`geminiSuggested`,`notificationId`,`recurrenceType`,`recurrenceInterval`,`recurrenceEndDate`,`recurrenceParentId`,`recurrenceIndex`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Task entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTitle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTitle());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescription());
        }
        statement.bindLong(4, entity.getEstimatedMinutes());
        final String _tmp = __converters.fromPriority(entity.getPriority());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        final String _tmp_1 = __converters.fromTaskType(entity.getTaskType());
        if (_tmp_1 == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp_1);
        }
        final String _tmp_2 = __converters.fromTaskStatus(entity.getStatus());
        if (_tmp_2 == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp_2);
        }
        final String _tmp_3 = __converters.fromIntList(entity.getAllowedDaysOfWeek());
        if (_tmp_3 == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp_3);
        }
        final String _tmp_4 = __converters.fromStringList(entity.getAllowedSlotTypes());
        if (_tmp_4 == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, _tmp_4);
        }
        final String _tmp_5 = __converters.fromLongList(entity.getDependsOnTaskIds());
        if (_tmp_5 == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp_5);
        }
        final String _tmp_6 = __converters.fromLongList(entity.getSuccessorTaskIds());
        if (_tmp_6 == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, _tmp_6);
        }
        if (entity.getScheduledStartTime() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getScheduledStartTime());
        }
        if (entity.getScheduledEndTime() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getScheduledEndTime());
        }
        if (entity.getDeadline() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getDeadline());
        }
        if (entity.getCompletedAt() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getCompletedAt());
        }
        statement.bindLong(16, entity.getProgressPercent());
        statement.bindLong(17, entity.getCreatedAt());
        if (entity.getParentTaskId() == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, entity.getParentTaskId());
        }
        final int _tmp_7 = entity.isSubTask() ? 1 : 0;
        statement.bindLong(19, _tmp_7);
        final String _tmp_8 = __converters.fromApprovalStatus(entity.getApprovalStatus());
        if (_tmp_8 == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, _tmp_8);
        }
        final int _tmp_9 = entity.getGeminiSuggested() ? 1 : 0;
        statement.bindLong(21, _tmp_9);
        statement.bindLong(22, entity.getNotificationId());
        final String _tmp_10 = __converters.fromRecurrenceType(entity.getRecurrenceType());
        if (_tmp_10 == null) {
          statement.bindNull(23);
        } else {
          statement.bindString(23, _tmp_10);
        }
        statement.bindLong(24, entity.getRecurrenceInterval());
        if (entity.getRecurrenceEndDate() == null) {
          statement.bindNull(25);
        } else {
          statement.bindLong(25, entity.getRecurrenceEndDate());
        }
        if (entity.getRecurrenceParentId() == null) {
          statement.bindNull(26);
        } else {
          statement.bindLong(26, entity.getRecurrenceParentId());
        }
        statement.bindLong(27, entity.getRecurrenceIndex());
      }
    };
    this.__deletionAdapterOfTask = new EntityDeletionOrUpdateAdapter<Task>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `tasks` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Task entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTask = new EntityDeletionOrUpdateAdapter<Task>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `tasks` SET `id` = ?,`title` = ?,`description` = ?,`estimatedMinutes` = ?,`priority` = ?,`taskType` = ?,`status` = ?,`allowedDaysOfWeek` = ?,`allowedSlotTypes` = ?,`dependsOnTaskIds` = ?,`successorTaskIds` = ?,`scheduledStartTime` = ?,`scheduledEndTime` = ?,`deadline` = ?,`completedAt` = ?,`progressPercent` = ?,`createdAt` = ?,`parentTaskId` = ?,`isSubTask` = ?,`approvalStatus` = ?,`geminiSuggested` = ?,`notificationId` = ?,`recurrenceType` = ?,`recurrenceInterval` = ?,`recurrenceEndDate` = ?,`recurrenceParentId` = ?,`recurrenceIndex` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Task entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTitle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTitle());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescription());
        }
        statement.bindLong(4, entity.getEstimatedMinutes());
        final String _tmp = __converters.fromPriority(entity.getPriority());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        final String _tmp_1 = __converters.fromTaskType(entity.getTaskType());
        if (_tmp_1 == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp_1);
        }
        final String _tmp_2 = __converters.fromTaskStatus(entity.getStatus());
        if (_tmp_2 == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp_2);
        }
        final String _tmp_3 = __converters.fromIntList(entity.getAllowedDaysOfWeek());
        if (_tmp_3 == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp_3);
        }
        final String _tmp_4 = __converters.fromStringList(entity.getAllowedSlotTypes());
        if (_tmp_4 == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, _tmp_4);
        }
        final String _tmp_5 = __converters.fromLongList(entity.getDependsOnTaskIds());
        if (_tmp_5 == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp_5);
        }
        final String _tmp_6 = __converters.fromLongList(entity.getSuccessorTaskIds());
        if (_tmp_6 == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, _tmp_6);
        }
        if (entity.getScheduledStartTime() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getScheduledStartTime());
        }
        if (entity.getScheduledEndTime() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getScheduledEndTime());
        }
        if (entity.getDeadline() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getDeadline());
        }
        if (entity.getCompletedAt() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getCompletedAt());
        }
        statement.bindLong(16, entity.getProgressPercent());
        statement.bindLong(17, entity.getCreatedAt());
        if (entity.getParentTaskId() == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, entity.getParentTaskId());
        }
        final int _tmp_7 = entity.isSubTask() ? 1 : 0;
        statement.bindLong(19, _tmp_7);
        final String _tmp_8 = __converters.fromApprovalStatus(entity.getApprovalStatus());
        if (_tmp_8 == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, _tmp_8);
        }
        final int _tmp_9 = entity.getGeminiSuggested() ? 1 : 0;
        statement.bindLong(21, _tmp_9);
        statement.bindLong(22, entity.getNotificationId());
        final String _tmp_10 = __converters.fromRecurrenceType(entity.getRecurrenceType());
        if (_tmp_10 == null) {
          statement.bindNull(23);
        } else {
          statement.bindString(23, _tmp_10);
        }
        statement.bindLong(24, entity.getRecurrenceInterval());
        if (entity.getRecurrenceEndDate() == null) {
          statement.bindNull(25);
        } else {
          statement.bindLong(25, entity.getRecurrenceEndDate());
        }
        if (entity.getRecurrenceParentId() == null) {
          statement.bindNull(26);
        } else {
          statement.bindLong(26, entity.getRecurrenceParentId());
        }
        statement.bindLong(27, entity.getRecurrenceIndex());
        statement.bindLong(28, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateTaskStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tasks SET status = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateTaskProgress = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tasks SET progressPercent = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfRescheduleTask = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tasks SET scheduledStartTime = ?, scheduledEndTime = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateApprovalStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tasks SET approvalStatus = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteTaskById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOldCompletedTasks = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks WHERE status = 'COMPLETED' AND completedAt < ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertTask(final Task task, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTask.insertAndReturnId(task);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertTasks(final List<Task> tasks,
      final Continuation<? super List<Long>> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<List<Long>>() {
      @Override
      @NonNull
      public List<Long> call() throws Exception {
        __db.beginTransaction();
        try {
          final List<Long> _result = __insertionAdapterOfTask.insertAndReturnIdsList(tasks);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTask(final Task task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfTask.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTask(final Task task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTask.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTaskStatus(final long id, final TaskStatus status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTaskStatus.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.fromTaskStatus(status);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _tmp);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateTaskStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTaskProgress(final long id, final int progress,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTaskProgress.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, progress);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateTaskProgress.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object rescheduleTask(final long id, final long start, final long end,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfRescheduleTask.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, start);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, end);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfRescheduleTask.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateApprovalStatus(final long id, final ApprovalStatus status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateApprovalStatus.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.fromApprovalStatus(status);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _tmp);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateApprovalStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTaskById(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteTaskById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteTaskById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteOldCompletedTasks(final long olderThanTimestamp,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldCompletedTasks.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, olderThanTimestamp);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteOldCompletedTasks.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Task>> getAllTasks() {
    final String _sql = "SELECT * FROM tasks ORDER BY scheduledStartTime ASC, createdAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getTaskById(final long id, final Continuation<? super Task> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Task>() {
      @Override
      @Nullable
      public Task call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final Task _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _result = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<Task> getTaskByIdAsLiveData(final long id) {
    final String _sql = "SELECT * FROM tasks WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<Task>() {
      @Override
      @Nullable
      public Task call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final Task _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _result = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Task>> getTasksForDay(final long dayStart, final long dayEnd) {
    final String _sql = "SELECT * FROM tasks WHERE scheduledStartTime >= ? AND scheduledStartTime < ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, dayStart);
    _argIndex = 2;
    _statement.bindLong(_argIndex, dayEnd);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<Task>> getTasksForDayFlow(final long dayStart, final long dayEnd) {
    final String _sql = "SELECT * FROM tasks WHERE scheduledStartTime >= ? AND scheduledStartTime < ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, dayStart);
    _argIndex = 2;
    _statement.bindLong(_argIndex, dayEnd);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Task>> getTasksForWeek(final long weekStart, final long weekEnd) {
    final String _sql = "SELECT * FROM tasks WHERE scheduledStartTime >= ? AND scheduledStartTime < ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, weekStart);
    _argIndex = 2;
    _statement.bindLong(_argIndex, weekEnd);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<Task>> getTasksForWeekFlow(final long weekStart, final long weekEnd) {
    final String _sql = "SELECT * FROM tasks WHERE scheduledStartTime >= ? AND scheduledStartTime < ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, weekStart);
    _argIndex = 2;
    _statement.bindLong(_argIndex, weekEnd);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Task>> getTasksForMonth(final long monthStart, final long monthEnd) {
    final String _sql = "SELECT * FROM tasks WHERE scheduledStartTime >= ? AND scheduledStartTime < ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, monthStart);
    _argIndex = 2;
    _statement.bindLong(_argIndex, monthEnd);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<Task>> getTasksForMonthFlow(final long monthStart, final long monthEnd) {
    final String _sql = "SELECT * FROM tasks WHERE scheduledStartTime >= ? AND scheduledStartTime < ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, monthStart);
    _argIndex = 2;
    _statement.bindLong(_argIndex, monthEnd);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Task>> getSubTasksForTask(final long parentId) {
    final String _sql = "SELECT * FROM tasks WHERE parentTaskId = ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, parentId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSubTasksForTaskSync(final long parentId,
      final Continuation<? super List<Task>> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE parentTaskId = ? ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, parentId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Task>> getTasksByApprovalStatus(final ApprovalStatus status) {
    final String _sql = "SELECT * FROM tasks WHERE approvalStatus = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final String _tmp = __converters.fromApprovalStatus(status);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp_1);
            final TaskType _tmpTaskType;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_2);
            final TaskStatus _tmpStatus;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_3);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_4);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_5);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_6);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_7;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_7);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_8;
            _tmp_8 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_8 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_9;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_9);
            final boolean _tmpGeminiSuggested;
            final int _tmp_10;
            _tmp_10 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_10 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_11;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_11 = null;
            } else {
              _tmp_11 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_11);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getOverdueTasks(final long now,
      final Continuation<? super List<Task>> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE status NOT IN ('COMPLETED') AND scheduledEndTime < ? AND scheduledEndTime IS NOT NULL";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getUnscheduledTasks(final Continuation<? super List<Task>> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE status NOT IN ('COMPLETED') AND scheduledEndTime IS NULL";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getScheduledTasksInRange(final long start, final long end,
      final Continuation<? super List<Task>> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE scheduledStartTime < ? AND scheduledEndTime > ? AND status NOT IN ('COMPLETED') ORDER BY scheduledStartTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, end);
    _argIndex = 2;
    _statement.bindLong(_argIndex, start);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Task>> getParentTasks() {
    final String _sql = "SELECT * FROM tasks WHERE isSubTask = 0 AND approvalStatus = 'APPROVED' ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Task>> getRecurringInstances(final long parentId) {
    final String _sql = "SELECT * FROM tasks WHERE recurrenceParentId = ? ORDER BY recurrenceIndex ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, parentId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"tasks"}, false, new Callable<List<Task>>() {
      @Override
      @Nullable
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getRecurringInstancesSync(final long parentId,
      final Continuation<? super List<Task>> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE recurrenceParentId = ? ORDER BY recurrenceIndex ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, parentId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Task>>() {
      @Override
      @NonNull
      public List<Task> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedMinutes");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfTaskType = CursorUtil.getColumnIndexOrThrow(_cursor, "taskType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAllowedDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedDaysOfWeek");
          final int _cursorIndexOfAllowedSlotTypes = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedSlotTypes");
          final int _cursorIndexOfDependsOnTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "dependsOnTaskIds");
          final int _cursorIndexOfSuccessorTaskIds = CursorUtil.getColumnIndexOrThrow(_cursor, "successorTaskIds");
          final int _cursorIndexOfScheduledStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledStartTime");
          final int _cursorIndexOfScheduledEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledEndTime");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfParentTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "parentTaskId");
          final int _cursorIndexOfIsSubTask = CursorUtil.getColumnIndexOrThrow(_cursor, "isSubTask");
          final int _cursorIndexOfApprovalStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "approvalStatus");
          final int _cursorIndexOfGeminiSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "geminiSuggested");
          final int _cursorIndexOfNotificationId = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationId");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceType");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceInterval");
          final int _cursorIndexOfRecurrenceEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceEndDate");
          final int _cursorIndexOfRecurrenceParentId = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceParentId");
          final int _cursorIndexOfRecurrenceIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrenceIndex");
          final List<Task> _result = new ArrayList<Task>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Task _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final Priority _tmpPriority;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfPriority)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfPriority);
            }
            _tmpPriority = __converters.toPriority(_tmp);
            final TaskType _tmpTaskType;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfTaskType)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfTaskType);
            }
            _tmpTaskType = __converters.toTaskType(_tmp_1);
            final TaskStatus _tmpStatus;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toTaskStatus(_tmp_2);
            final List<Integer> _tmpAllowedDaysOfWeek;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfAllowedDaysOfWeek)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfAllowedDaysOfWeek);
            }
            _tmpAllowedDaysOfWeek = __converters.toIntList(_tmp_3);
            final List<String> _tmpAllowedSlotTypes;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfAllowedSlotTypes)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfAllowedSlotTypes);
            }
            _tmpAllowedSlotTypes = __converters.toStringList(_tmp_4);
            final List<Long> _tmpDependsOnTaskIds;
            final String _tmp_5;
            if (_cursor.isNull(_cursorIndexOfDependsOnTaskIds)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getString(_cursorIndexOfDependsOnTaskIds);
            }
            _tmpDependsOnTaskIds = __converters.toLongList(_tmp_5);
            final List<Long> _tmpSuccessorTaskIds;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfSuccessorTaskIds)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfSuccessorTaskIds);
            }
            _tmpSuccessorTaskIds = __converters.toLongList(_tmp_6);
            final Long _tmpScheduledStartTime;
            if (_cursor.isNull(_cursorIndexOfScheduledStartTime)) {
              _tmpScheduledStartTime = null;
            } else {
              _tmpScheduledStartTime = _cursor.getLong(_cursorIndexOfScheduledStartTime);
            }
            final Long _tmpScheduledEndTime;
            if (_cursor.isNull(_cursorIndexOfScheduledEndTime)) {
              _tmpScheduledEndTime = null;
            } else {
              _tmpScheduledEndTime = _cursor.getLong(_cursorIndexOfScheduledEndTime);
            }
            final Long _tmpDeadline;
            if (_cursor.isNull(_cursorIndexOfDeadline)) {
              _tmpDeadline = null;
            } else {
              _tmpDeadline = _cursor.getLong(_cursorIndexOfDeadline);
            }
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final int _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getInt(_cursorIndexOfProgressPercent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpParentTaskId;
            if (_cursor.isNull(_cursorIndexOfParentTaskId)) {
              _tmpParentTaskId = null;
            } else {
              _tmpParentTaskId = _cursor.getLong(_cursorIndexOfParentTaskId);
            }
            final boolean _tmpIsSubTask;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfIsSubTask);
            _tmpIsSubTask = _tmp_7 != 0;
            final ApprovalStatus _tmpApprovalStatus;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfApprovalStatus)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfApprovalStatus);
            }
            _tmpApprovalStatus = __converters.toApprovalStatus(_tmp_8);
            final boolean _tmpGeminiSuggested;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfGeminiSuggested);
            _tmpGeminiSuggested = _tmp_9 != 0;
            final int _tmpNotificationId;
            _tmpNotificationId = _cursor.getInt(_cursorIndexOfNotificationId);
            final RecurrenceType _tmpRecurrenceType;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfRecurrenceType)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfRecurrenceType);
            }
            _tmpRecurrenceType = __converters.toRecurrenceType(_tmp_10);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final Long _tmpRecurrenceEndDate;
            if (_cursor.isNull(_cursorIndexOfRecurrenceEndDate)) {
              _tmpRecurrenceEndDate = null;
            } else {
              _tmpRecurrenceEndDate = _cursor.getLong(_cursorIndexOfRecurrenceEndDate);
            }
            final Long _tmpRecurrenceParentId;
            if (_cursor.isNull(_cursorIndexOfRecurrenceParentId)) {
              _tmpRecurrenceParentId = null;
            } else {
              _tmpRecurrenceParentId = _cursor.getLong(_cursorIndexOfRecurrenceParentId);
            }
            final int _tmpRecurrenceIndex;
            _tmpRecurrenceIndex = _cursor.getInt(_cursorIndexOfRecurrenceIndex);
            _item = new Task(_tmpId,_tmpTitle,_tmpDescription,_tmpEstimatedMinutes,_tmpPriority,_tmpTaskType,_tmpStatus,_tmpAllowedDaysOfWeek,_tmpAllowedSlotTypes,_tmpDependsOnTaskIds,_tmpSuccessorTaskIds,_tmpScheduledStartTime,_tmpScheduledEndTime,_tmpDeadline,_tmpCompletedAt,_tmpProgressPercent,_tmpCreatedAt,_tmpParentTaskId,_tmpIsSubTask,_tmpApprovalStatus,_tmpGeminiSuggested,_tmpNotificationId,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceEndDate,_tmpRecurrenceParentId,_tmpRecurrenceIndex);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
