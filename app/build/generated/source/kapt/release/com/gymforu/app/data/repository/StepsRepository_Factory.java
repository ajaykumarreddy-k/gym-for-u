package com.gymforu.app.data.repository;

import com.gymforu.app.data.local.StepsDao;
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
public final class StepsRepository_Factory implements Factory<StepsRepository> {
  private final Provider<StepsDao> daoProvider;

  public StepsRepository_Factory(Provider<StepsDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public StepsRepository get() {
    return newInstance(daoProvider.get());
  }

  public static StepsRepository_Factory create(Provider<StepsDao> daoProvider) {
    return new StepsRepository_Factory(daoProvider);
  }

  public static StepsRepository newInstance(StepsDao dao) {
    return new StepsRepository(dao);
  }
}
