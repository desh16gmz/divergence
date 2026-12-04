package com.agupta07505.smartisland;

import com.agupta07505.smartisland.data.INotificationRepository;
import com.agupta07505.smartisland.data.SmartIslandSettingsRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<SmartIslandSettingsRepository> settingsRepositoryProvider;

  private final Provider<INotificationRepository> notificationRepositoryProvider;

  private MainActivity_MembersInjector(
      Provider<SmartIslandSettingsRepository> settingsRepositoryProvider,
      Provider<INotificationRepository> notificationRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.notificationRepositoryProvider = notificationRepositoryProvider;
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
    injectNotificationRepository(instance, notificationRepositoryProvider.get());
  }

  public static MembersInjector<MainActivity> create(
      Provider<SmartIslandSettingsRepository> settingsRepositoryProvider,
      Provider<INotificationRepository> notificationRepositoryProvider) {
    return new MainActivity_MembersInjector(settingsRepositoryProvider, notificationRepositoryProvider);
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.MainActivity.settingsRepository")
  public static void injectSettingsRepository(MainActivity instance,
      SmartIslandSettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.MainActivity.notificationRepository")
  public static void injectNotificationRepository(MainActivity instance,
      INotificationRepository notificationRepository) {
    instance.notificationRepository = notificationRepository;
  }
}
