package com.calendartodo.app.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.calendartodo.app.data.repository.TaskRepository;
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
public final class CleanupWorker_Factory {
  private final Provider<TaskRepository> taskRepositoryProvider;

  public CleanupWorker_Factory(Provider<TaskRepository> taskRepositoryProvider) {
    this.taskRepositoryProvider = taskRepositoryProvider;
  }

  public CleanupWorker get(Context context, WorkerParameters workerParams) {
    return newInstance(context, workerParams, taskRepositoryProvider.get());
  }

  public static CleanupWorker_Factory create(Provider<TaskRepository> taskRepositoryProvider) {
    return new CleanupWorker_Factory(taskRepositoryProvider);
  }

  public static CleanupWorker newInstance(Context context, WorkerParameters workerParams,
      TaskRepository taskRepository) {
    return new CleanupWorker(context, workerParams, taskRepository);
  }
}
