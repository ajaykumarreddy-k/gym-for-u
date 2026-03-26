package com.gymforu.app.ui.steps;

import com.gymforu.app.data.local.UserPreferences;
import com.gymforu.app.data.repository.StepsRepository;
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
public final class StepsViewModel_Factory implements Factory<StepsViewModel> {
  private final Provider<StepsRepository> stepsRepoProvider;

  private final Provider<UserPreferences> prefsProvider;

  public StepsViewModel_Factory(Provider<StepsRepository> stepsRepoProvider,
      Provider<UserPreferences> prefsProvider) {
    this.stepsRepoProvider = stepsRepoProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public StepsViewModel get() {
    return newInstance(stepsRepoProvider.get(), prefsProvider.get());
  }

  public static StepsViewModel_Factory create(Provider<StepsRepository> stepsRepoProvider,
      Provider<UserPreferences> prefsProvider) {
    return new StepsViewModel_Factory(stepsRepoProvider, prefsProvider);
  }

  public static StepsViewModel newInstance(StepsRepository stepsRepo, UserPreferences prefs) {
    return new StepsViewModel(stepsRepo, prefs);
  }
}
