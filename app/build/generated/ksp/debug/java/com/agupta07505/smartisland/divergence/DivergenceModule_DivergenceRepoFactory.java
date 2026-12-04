package com.agupta07505.smartisland.divergence;

import android.content.Context;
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
public final class DivergenceModule_DivergenceRepoFactory implements Factory<DivergenceRepository> {
  private final Provider<Context> cProvider;

  private DivergenceModule_DivergenceRepoFactory(Provider<Context> cProvider) {
    this.cProvider = cProvider;
  }

  @Override
  public DivergenceRepository get() {
    return divergenceRepo(cProvider.get());
  }

  public static DivergenceModule_DivergenceRepoFactory create(Provider<Context> cProvider) {
    return new DivergenceModule_DivergenceRepoFactory(cProvider);
  }

  public static DivergenceRepository divergenceRepo(Context c) {
    return Preconditions.checkNotNullFromProvides(DivergenceModule.INSTANCE.divergenceRepo(c));
  }
}
