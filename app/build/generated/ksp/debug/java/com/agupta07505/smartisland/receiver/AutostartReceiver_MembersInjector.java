package com.agupta07505.smartisland.receiver;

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
public final class AutostartReceiver_MembersInjector implements MembersInjector<AutostartReceiver> {
  private final Provider<SmartIslandSettingsRepository> settingsRepositoryProvider;

  private AutostartReceiver_MembersInjector(
      Provider<SmartIslandSettingsRepository> settingsRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public void injectMembers(AutostartReceiver instance) {
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
  }

  public static MembersInjector<AutostartReceiver> create(
      Provider<SmartIslandSettingsRepository> settingsRepositoryProvider) {
    return new AutostartReceiver_MembersInjector(settingsRepositoryProvider);
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.receiver.AutostartReceiver.settingsRepository")
  public static void injectSettingsRepository(AutostartReceiver instance,
      SmartIslandSettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }
}
