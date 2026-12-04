package com.agupta07505.smartisland.data;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class NotificationHistoryRepository_Factory implements Factory<NotificationHistoryRepository> {
  private final Provider<Context> contextProvider;

  private NotificationHistoryRepository_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public NotificationHistoryRepository get() {
    return newInstance(contextProvider.get());
  }

  public static NotificationHistoryRepository_Factory create(Provider<Context> contextProvider) {
    return new NotificationHistoryRepository_Factory(contextProvider);
  }

  public static NotificationHistoryRepository newInstance(Context context) {
    return new NotificationHistoryRepository(context);
  }
}
