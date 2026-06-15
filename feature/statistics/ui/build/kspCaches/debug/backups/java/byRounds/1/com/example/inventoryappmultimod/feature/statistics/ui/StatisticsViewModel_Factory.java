package com.example.inventoryappmultimod.feature.statistics.ui;

import com.example.inventoryappmultimod.feature.statistics.domain.usecase.GetStatisticsDataUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class StatisticsViewModel_Factory implements Factory<StatisticsViewModel> {
  private final Provider<GetStatisticsDataUseCase> getStatisticsDataUseCaseProvider;

  public StatisticsViewModel_Factory(
      Provider<GetStatisticsDataUseCase> getStatisticsDataUseCaseProvider) {
    this.getStatisticsDataUseCaseProvider = getStatisticsDataUseCaseProvider;
  }

  @Override
  public StatisticsViewModel get() {
    return newInstance(getStatisticsDataUseCaseProvider.get());
  }

  public static StatisticsViewModel_Factory create(
      Provider<GetStatisticsDataUseCase> getStatisticsDataUseCaseProvider) {
    return new StatisticsViewModel_Factory(getStatisticsDataUseCaseProvider);
  }

  public static StatisticsViewModel newInstance(GetStatisticsDataUseCase getStatisticsDataUseCase) {
    return new StatisticsViewModel(getStatisticsDataUseCase);
  }
}
