package com.gymforu.app.ui.scanner;

import com.gymforu.app.data.repository.FoodRepository;
import com.gymforu.app.data.repository.GeminiRepository;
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
public final class ScannerViewModel_Factory implements Factory<ScannerViewModel> {
  private final Provider<FoodRepository> foodRepoProvider;

  private final Provider<GeminiRepository> geminiRepoProvider;

  public ScannerViewModel_Factory(Provider<FoodRepository> foodRepoProvider,
      Provider<GeminiRepository> geminiRepoProvider) {
    this.foodRepoProvider = foodRepoProvider;
    this.geminiRepoProvider = geminiRepoProvider;
  }

  @Override
  public ScannerViewModel get() {
    return newInstance(foodRepoProvider.get(), geminiRepoProvider.get());
  }

  public static ScannerViewModel_Factory create(Provider<FoodRepository> foodRepoProvider,
      Provider<GeminiRepository> geminiRepoProvider) {
    return new ScannerViewModel_Factory(foodRepoProvider, geminiRepoProvider);
  }

  public static ScannerViewModel newInstance(FoodRepository foodRepo, GeminiRepository geminiRepo) {
    return new ScannerViewModel(foodRepo, geminiRepo);
  }
}
