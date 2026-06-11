package com.calendartodo.app.data.remote;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class GeminiRepository_Factory implements Factory<GeminiRepository> {
  private final Provider<GeminiApiService> apiProvider;

  public GeminiRepository_Factory(Provider<GeminiApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public GeminiRepository get() {
    return newInstance(apiProvider.get());
  }

  public static GeminiRepository_Factory create(Provider<GeminiApiService> apiProvider) {
    return new GeminiRepository_Factory(apiProvider);
  }

  public static GeminiRepository newInstance(GeminiApiService api) {
    return new GeminiRepository(api);
  }
}
