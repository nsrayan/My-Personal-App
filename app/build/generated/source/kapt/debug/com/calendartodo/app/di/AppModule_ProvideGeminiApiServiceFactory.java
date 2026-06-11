package com.calendartodo.app.di;

import com.calendartodo.app.data.remote.GeminiApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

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
public final class AppModule_ProvideGeminiApiServiceFactory implements Factory<GeminiApiService> {
  private final Provider<OkHttpClient> okHttpClientProvider;

  public AppModule_ProvideGeminiApiServiceFactory(Provider<OkHttpClient> okHttpClientProvider) {
    this.okHttpClientProvider = okHttpClientProvider;
  }

  @Override
  public GeminiApiService get() {
    return provideGeminiApiService(okHttpClientProvider.get());
  }

  public static AppModule_ProvideGeminiApiServiceFactory create(
      Provider<OkHttpClient> okHttpClientProvider) {
    return new AppModule_ProvideGeminiApiServiceFactory(okHttpClientProvider);
  }

  public static GeminiApiService provideGeminiApiService(OkHttpClient okHttpClient) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGeminiApiService(okHttpClient));
  }
}
