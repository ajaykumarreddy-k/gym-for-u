package com.gymforu.app.data.repository;

import android.content.Context;
import com.gymforu.app.data.local.UserPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class GeminiRepository_Factory implements Factory<GeminiRepository> {
  private final Provider<UserPreferences> userPrefsProvider;

  private final Provider<Context> contextProvider;

  public GeminiRepository_Factory(Provider<UserPreferences> userPrefsProvider,
      Provider<Context> contextProvider) {
    this.userPrefsProvider = userPrefsProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public GeminiRepository get() {
    return newInstance(userPrefsProvider.get(), contextProvider.get());
  }

  public static GeminiRepository_Factory create(Provider<UserPreferences> userPrefsProvider,
      Provider<Context> contextProvider) {
    return new GeminiRepository_Factory(userPrefsProvider, contextProvider);
  }

  public static GeminiRepository newInstance(UserPreferences userPrefs, Context context) {
    return new GeminiRepository(userPrefs, context);
  }
}
