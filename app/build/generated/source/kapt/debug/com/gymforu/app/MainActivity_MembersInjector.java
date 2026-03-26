package com.gymforu.app;

import com.gymforu.app.data.local.UserPreferences;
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
    "KotlinInternalInJava"
})
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<UserPreferences> userPrefsProvider;

  public MainActivity_MembersInjector(Provider<UserPreferences> userPrefsProvider) {
    this.userPrefsProvider = userPrefsProvider;
  }

  public static MembersInjector<MainActivity> create(Provider<UserPreferences> userPrefsProvider) {
    return new MainActivity_MembersInjector(userPrefsProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectUserPrefs(instance, userPrefsProvider.get());
  }

  @InjectedFieldSignature("com.gymforu.app.MainActivity.userPrefs")
  public static void injectUserPrefs(MainActivity instance, UserPreferences userPrefs) {
    instance.userPrefs = userPrefs;
  }
}
