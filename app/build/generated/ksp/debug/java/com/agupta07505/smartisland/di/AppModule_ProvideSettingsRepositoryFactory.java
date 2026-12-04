package com.agupta07505.smartisland.di;

import android.content.Context;
import com.agupta07505.smartisland.data.SmartIslandSettingsRepository;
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
public final class AppModule_ProvideSettingsRepositoryFactory implements Factory<SmartIslandSettingsRepository> {
  private final Provider<Context> contextProvider;

  private AppModule_ProvideSettingsRepositoryFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SmartIslandSettingsRepository get() {
    return provideSettingsRepository(contextProvider.get());
  }

  public static AppModule_ProvideSettingsRepositoryFactory create(
      Provider<Context> contextProvider) {
    return new AppModule_ProvideSettingsRepositoryFactory(contextProvider);
  }

  public static SmartIslandSettingsRepository provideSettingsRepository(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSettingsRepository(context));
  }
}
