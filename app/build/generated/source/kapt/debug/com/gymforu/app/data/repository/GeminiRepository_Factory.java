package com.gymforu.app.data.repository;

import com.gymforu.app.data.local.UserPreferences;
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
    "KotlinInternalInJava"
})
public final class GeminiRepository_Factory implements Factory<GeminiRepository> {
  private final Provider<UserPreferences> userPrefsProvider;

  public GeminiRepository_Factory(Provider<UserPreferences> userPrefsProvider) {
    this.userPrefsProvider = userPrefsProvider;
  }

  @Override
  public GeminiRepository get() {
    return newInstance(userPrefsProvider.get());
  }

  public static GeminiRepository_Factory create(Provider<UserPreferences> userPrefsProvider) {
    return new GeminiRepository_Factory(userPrefsProvider);
  }

  public static GeminiRepository newInstance(UserPreferences userPrefs) {
    return new GeminiRepository(userPrefs);
  }
}
