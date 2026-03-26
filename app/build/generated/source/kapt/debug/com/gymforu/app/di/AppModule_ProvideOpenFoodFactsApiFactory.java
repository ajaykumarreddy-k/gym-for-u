package com.gymforu.app.di;

import com.gymforu.app.data.network.OpenFoodFactsApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class AppModule_ProvideOpenFoodFactsApiFactory implements Factory<OpenFoodFactsApi> {
  @Override
  public OpenFoodFactsApi get() {
    return provideOpenFoodFactsApi();
  }

  public static AppModule_ProvideOpenFoodFactsApiFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static OpenFoodFactsApi provideOpenFoodFactsApi() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideOpenFoodFactsApi());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideOpenFoodFactsApiFactory INSTANCE = new AppModule_ProvideOpenFoodFactsApiFactory();
  }
}
