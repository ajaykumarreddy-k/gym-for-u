package com.gymforu.app.ui.dashboard;

import com.gymforu.app.data.local.UserPreferences;
import com.gymforu.app.data.repository.FoodRepository;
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<StepsRepository> repoProvider;

  private final Provider<FoodRepository> foodRepoProvider;

  private final Provider<UserPreferences> userPrefsProvider;

  public DashboardViewModel_Factory(Provider<StepsRepository> repoProvider,
      Provider<FoodRepository> foodRepoProvider, Provider<UserPreferences> userPrefsProvider) {
    this.repoProvider = repoProvider;
    this.foodRepoProvider = foodRepoProvider;
    this.userPrefsProvider = userPrefsProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(repoProvider.get(), foodRepoProvider.get(), userPrefsProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<StepsRepository> repoProvider,
      Provider<FoodRepository> foodRepoProvider, Provider<UserPreferences> userPrefsProvider) {
    return new DashboardViewModel_Factory(repoProvider, foodRepoProvider, userPrefsProvider);
  }

  public static DashboardViewModel newInstance(StepsRepository repo, FoodRepository foodRepo,
      UserPreferences userPrefs) {
    return new DashboardViewModel(repo, foodRepo, userPrefs);
  }
}
