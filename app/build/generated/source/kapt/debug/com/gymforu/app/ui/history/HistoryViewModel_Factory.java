package com.gymforu.app.ui.history;

import com.gymforu.app.data.repository.FoodRepository;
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
public final class HistoryViewModel_Factory implements Factory<HistoryViewModel> {
  private final Provider<FoodRepository> foodRepoProvider;

  public HistoryViewModel_Factory(Provider<FoodRepository> foodRepoProvider) {
    this.foodRepoProvider = foodRepoProvider;
  }

  @Override
  public HistoryViewModel get() {
    return newInstance(foodRepoProvider.get());
  }

  public static HistoryViewModel_Factory create(Provider<FoodRepository> foodRepoProvider) {
    return new HistoryViewModel_Factory(foodRepoProvider);
  }

  public static HistoryViewModel newInstance(FoodRepository foodRepo) {
    return new HistoryViewModel(foodRepo);
  }
}
