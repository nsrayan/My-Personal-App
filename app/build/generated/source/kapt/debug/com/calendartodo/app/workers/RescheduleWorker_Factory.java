package com.calendartodo.app.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.calendartodo.app.data.repository.TaskRepository;
import com.calendartodo.app.notifications.AlarmScheduler;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class RescheduleWorker_Factory {
  private final Provider<TaskRepository> taskRepositoryProvider;

  private final Provider<AlarmScheduler> alarmSchedulerProvider;

  public RescheduleWorker_Factory(Provider<TaskRepository> taskRepositoryProvider,
      Provider<AlarmScheduler> alarmSchedulerProvider) {
    this.taskRepositoryProvider = taskRepositoryProvider;
    this.alarmSchedulerProvider = alarmSchedulerProvider;
  }

  public RescheduleWorker get(Context context, WorkerParameters workerParams) {
    return newInstance(context, workerParams, taskRepositoryProvider.get(), alarmSchedulerProvider.get());
  }

  public static RescheduleWorker_Factory create(Provider<TaskRepository> taskRepositoryProvider,
      Provider<AlarmScheduler> alarmSchedulerProvider) {
    return new RescheduleWorker_Factory(taskRepositoryProvider, alarmSchedulerProvider);
  }

  public static RescheduleWorker newInstance(Context context, WorkerParameters workerParams,
      TaskRepository taskRepository, AlarmScheduler alarmScheduler) {
    return new RescheduleWorker(context, workerParams, taskRepository, alarmScheduler);
  }
}
