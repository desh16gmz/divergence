package com.agupta07505.smartisland.di;

import com.agupta07505.smartisland.data.INotificationRepository;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class AppModule_ProvideNotificationRepositoryFactory implements Factory<INotificationRepository> {
  @Override
  public INotificationRepository get() {
    return provideNotificationRepository();
  }

  public static AppModule_ProvideNotificationRepositoryFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static INotificationRepository provideNotificationRepository() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNotificationRepository());
  }

  private static final class InstanceHolder {
    static final AppModule_ProvideNotificationRepositoryFactory INSTANCE = new AppModule_ProvideNotificationRepositoryFactory();
  }
}
