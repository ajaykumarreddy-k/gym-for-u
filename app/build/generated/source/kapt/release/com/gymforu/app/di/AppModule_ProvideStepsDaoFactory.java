package com.gymforu.app.di;

import com.gymforu.app.data.local.GymForUDatabase;
import com.gymforu.app.data.local.StepsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideStepsDaoFactory implements Factory<StepsDao> {
  private final Provider<GymForUDatabase> dbProvider;

  public AppModule_ProvideStepsDaoFactory(Provider<GymForUDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public StepsDao get() {
    return provideStepsDao(dbProvider.get());
  }

  public static AppModule_ProvideStepsDaoFactory create(Provider<GymForUDatabase> dbProvider) {
    return new AppModule_ProvideStepsDaoFactory(dbProvider);
  }

  public static StepsDao provideStepsDao(GymForUDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideStepsDao(db));
  }
}
