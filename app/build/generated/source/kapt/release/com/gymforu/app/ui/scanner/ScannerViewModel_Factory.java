package com.gymforu.app.ui.scanner;

import com.gymforu.app.data.repository.FoodRepository;
import com.gymforu.app.data.repository.GeminiRepository;
import com.gymforu.app.data.repository.TFLiteRepository;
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

  private final Provider<TFLiteRepository> tfliteRepoProvider;

  public ScannerViewModel_Factory(Provider<FoodRepository> foodRepoProvider,
      Provider<GeminiRepository> geminiRepoProvider,
      Provider<TFLiteRepository> tfliteRepoProvider) {
    this.foodRepoProvider = foodRepoProvider;
    this.geminiRepoProvider = geminiRepoProvider;
    this.tfliteRepoProvider = tfliteRepoProvider;
  }

  @Override
  public ScannerViewModel get() {
    return newInstance(foodRepoProvider.get(), geminiRepoProvider.get(), tfliteRepoProvider.get());
  }

  public static ScannerViewModel_Factory create(Provider<FoodRepository> foodRepoProvider,
      Provider<GeminiRepository> geminiRepoProvider,
      Provider<TFLiteRepository> tfliteRepoProvider) {
    return new ScannerViewModel_Factory(foodRepoProvider, geminiRepoProvider, tfliteRepoProvider);
  }

  public static ScannerViewModel newInstance(FoodRepository foodRepo, GeminiRepository geminiRepo,
      TFLiteRepository tfliteRepo) {
    return new ScannerViewModel(foodRepo, geminiRepo, tfliteRepo);
  }
}
