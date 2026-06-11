package com.calendartodo.app;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class CalendarTodoApp_MembersInjector implements MembersInjector<CalendarTodoApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public CalendarTodoApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<CalendarTodoApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new CalendarTodoApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(CalendarTodoApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.calendartodo.app.CalendarTodoApp.workerFactory")
  public static void injectWorkerFactory(CalendarTodoApp instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
