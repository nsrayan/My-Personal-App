package com.calendartodo.app.ui.task;

import com.calendartodo.app.data.datastore.SettingsDataStore;
import com.calendartodo.app.data.remote.GeminiRepository;
import com.calendartodo.app.data.repository.TaskRepository;
import com.calendartodo.app.notifications.AlarmScheduler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class TaskViewModel_Factory implements Factory<TaskViewModel> {
  private final Provider<TaskRepository> repositoryProvider;

  private final Provider<GeminiRepository> geminiRepositoryProvider;

  private final Provider<AlarmScheduler> alarmSchedulerProvider;

  private final Provider<SettingsDataStore> settingsDataStoreProvider;

  public TaskViewModel_Factory(Provider<TaskRepository> repositoryProvider,
      Provider<GeminiRepository> geminiRepositoryProvider,
      Provider<AlarmScheduler> alarmSchedulerProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    this.repositoryProvider = repositoryProvider;
    this.geminiRepositoryProvider = geminiRepositoryProvider;
    this.alarmSchedulerProvider = alarmSchedulerProvider;
    this.settingsDataStoreProvider = settingsDataStoreProvider;
  }

  @Override
  public TaskViewModel get() {
    return newInstance(repositoryProvider.get(), geminiRepositoryProvider.get(), alarmSchedulerProvider.get(), settingsDataStoreProvider.get());
  }

  public static TaskViewModel_Factory create(Provider<TaskRepository> repositoryProvider,
      Provider<GeminiRepository> geminiRepositoryProvider,
      Provider<AlarmScheduler> alarmSchedulerProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    return new TaskViewModel_Factory(repositoryProvider, geminiRepositoryProvider, alarmSchedulerProvider, settingsDataStoreProvider);
  }

  public static TaskViewModel newInstance(TaskRepository repository,
      GeminiRepository geminiRepository, AlarmScheduler alarmScheduler,
      SettingsDataStore settingsDataStore) {
    return new TaskViewModel(repository, geminiRepository, alarmScheduler, settingsDataStore);
  }
}
