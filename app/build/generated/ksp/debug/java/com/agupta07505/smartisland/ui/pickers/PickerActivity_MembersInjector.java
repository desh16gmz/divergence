package com.agupta07505.smartisland.ui.pickers;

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
public final class PickerActivity_MembersInjector implements MembersInjector<PickerActivity> {
  private final Provider<SmartIslandSettingsRepository> settingsRepositoryProvider;

  private PickerActivity_MembersInjector(
      Provider<SmartIslandSettingsRepository> settingsRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public void injectMembers(PickerActivity instance) {
    injectSettingsRepository(instance, settingsRepositoryProvider.get());
  }

  public static MembersInjector<PickerActivity> create(
      Provider<SmartIslandSettingsRepository> settingsRepositoryProvider) {
    return new PickerActivity_MembersInjector(settingsRepositoryProvider);
  }

  @InjectedFieldSignature("com.agupta07505.smartisland.ui.pickers.PickerActivity.settingsRepository")
  public static void injectSettingsRepository(PickerActivity instance,
      SmartIslandSettingsRepository settingsRepository) {
    instance.settingsRepository = settingsRepository;
  }
}
