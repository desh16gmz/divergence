package com.agupta07505.smartisland.service;

import com.agupta07505.smartisland.data.INotificationHistoryRepository;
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
public final class SmartIslandNotificationListenerService_MembersInjector implements MembersInjector<SmartIslandNotificationListenerService> {
  private final Provider<SmartIslandSettingsRepository> repositoryProvider;

  private final Provider<INotificationRepository> notificationRepositoryProvider;

  private final Provider<INotificationHistoryRepository> historyRepositoryProvider;

  private SmartIslandNotificationListenerService_MembersInjector(
      Provider<SmartIslandSettingsRepository> repositoryProvider,
      Provider<INotificationRepository> notificationRepositoryProvider,
      Provider<INotificationHistoryRepository> historyRepositoryProvider) {
    this.repositoryProvider = repositoryProvider;
    this.notificationRepositoryProvider = notificationRepositoryProvider;
    this.historyRepositoryProvider = historyRepositoryProvider;
  }

  @Override
  public void injectMembers(SmartIslandNotificationListenerService instance) {
    injectRepository(instance, repositoryProvider.get());
    injectNotificationRepository(instance, notificationRepositoryProvider.get());
    injectHistoryRepository(instance, historyRepositoryProvider.get());
  }

  public static MembersInjector<SmartIslandNotificationListenerService> create(
      Provider<SmartIslandSettingsRepository> repositoryProvider,
      Provider<INotificationRepository> notificationRepositoryProvider,
      Provider<INotificationHistoryRepository> historyRepositoryProvider) {
    return new SmartIslandNotificationListenerService_MembersInjector(repositoryProvider, notificationRepositoryProvider, historyRepositoryProvider);
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.service.SmartIslandNotificationListenerService.repository")
  public static void injectRepository(SmartIslandNotificationListenerService instance,
      SmartIslandSettingsRepository repository) {
    instance.repository = repository;
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.service.SmartIslandNotificationListenerService.notificationRepository")
  public static void injectNotificationRepository(SmartIslandNotificationListenerService instance,
      INotificationRepository notificationRepository) {
    instance.notificationRepository = notificationRepository;
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.service.SmartIslandNotificationListenerService.historyRepository")
  public static void injectHistoryRepository(SmartIslandNotificationListenerService instance,
      INotificationHistoryRepository historyRepository) {
    instance.historyRepository = historyRepository;
  }
}
