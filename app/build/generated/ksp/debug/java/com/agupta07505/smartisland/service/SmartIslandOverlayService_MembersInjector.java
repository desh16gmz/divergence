package com.agupta07505.smartisland.service;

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
public final class SmartIslandOverlayService_MembersInjector implements MembersInjector<SmartIslandOverlayService> {
  private final Provider<SmartIslandSettingsRepository> repositoryProvider;

  private final Provider<INotificationRepository> notificationRepositoryProvider;

  private SmartIslandOverlayService_MembersInjector(
      Provider<SmartIslandSettingsRepository> repositoryProvider,
      Provider<INotificationRepository> notificationRepositoryProvider) {
    this.repositoryProvider = repositoryProvider;
    this.notificationRepositoryProvider = notificationRepositoryProvider;
  }

  @Override
  public void injectMembers(SmartIslandOverlayService instance) {
    injectRepository(instance, repositoryProvider.get());
    injectNotificationRepository(instance, notificationRepositoryProvider.get());
  }

  public static MembersInjector<SmartIslandOverlayService> create(
      Provider<SmartIslandSettingsRepository> repositoryProvider,
      Provider<INotificationRepository> notificationRepositoryProvider) {
    return new SmartIslandOverlayService_MembersInjector(repositoryProvider, notificationRepositoryProvider);
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.service.SmartIslandOverlayService.repository")
  public static void injectRepository(SmartIslandOverlayService instance,
      SmartIslandSettingsRepository repository) {
    instance.repository = repository;
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.service.SmartIslandOverlayService.notificationRepository")
  public static void injectNotificationRepository(SmartIslandOverlayService instance,
      INotificationRepository notificationRepository) {
    instance.notificationRepository = notificationRepository;
  }
}
