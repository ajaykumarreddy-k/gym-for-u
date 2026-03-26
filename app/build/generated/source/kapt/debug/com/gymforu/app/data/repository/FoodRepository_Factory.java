package com.gymforu.app.data.repository;

import com.gymforu.app.data.local.FoodDao;
import com.gymforu.app.data.network.OpenFoodFactsApi;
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
public final class FoodRepository_Factory implements Factory<FoodRepository> {
  private final Provider<OpenFoodFactsApi> apiProvider;

  private final Provider<FoodDao> foodDaoProvider;

  public FoodRepository_Factory(Provider<OpenFoodFactsApi> apiProvider,
      Provider<FoodDao> foodDaoProvider) {
    this.apiProvider = apiProvider;
    this.foodDaoProvider = foodDaoProvider;
  }

  @Override
  public FoodRepository get() {
    return newInstance(apiProvider.get(), foodDaoProvider.get());
  }

  public static FoodRepository_Factory create(Provider<OpenFoodFactsApi> apiProvider,
      Provider<FoodDao> foodDaoProvider) {
    return new FoodRepository_Factory(apiProvider, foodDaoProvider);
  }

  public static FoodRepository newInstance(OpenFoodFactsApi api, FoodDao foodDao) {
    return new FoodRepository(api, foodDao);
  }
}
