package com.agupta07505.smartisland.di;

import android.content.Context;
import com.agupta07505.smartisland.data.INotificationHistoryRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideNotificationHistoryRepositoryFactory implements Factory<INotificationHistoryRepository> {
  private final Provider<Context> contextProvider;

  private AppModule_ProvideNotificationHistoryRepositoryFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public INotificationHistoryRepository get() {
    return provideNotificationHistoryRepository(contextProvider.get());
  }

  public static AppModule_ProvideNotificationHistoryRepositoryFactory create(
      Provider<Context> contextProvider) {
    return new AppModule_ProvideNotificationHistoryRepositoryFactory(contextProvider);
  }

  public static INotificationHistoryRepository provideNotificationHistoryRepository(
      Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNotificationHistoryRepository(context));
  }
}
