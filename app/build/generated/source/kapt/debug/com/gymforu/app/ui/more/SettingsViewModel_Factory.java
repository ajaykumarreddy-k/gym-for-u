package com.gymforu.app.ui.more;

import com.gymforu.app.data.local.UserPreferences;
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
    "KotlinInternalInJava"
})
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<UserPreferences> userPrefsProvider;

  public SettingsViewModel_Factory(Provider<UserPreferences> userPrefsProvider) {
    this.userPrefsProvider = userPrefsProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(userPrefsProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<UserPreferences> userPrefsProvider) {
    return new SettingsViewModel_Factory(userPrefsProvider);
  }

  public static SettingsViewModel newInstance(UserPreferences userPrefs) {
    return new SettingsViewModel(userPrefs);
  }
}
