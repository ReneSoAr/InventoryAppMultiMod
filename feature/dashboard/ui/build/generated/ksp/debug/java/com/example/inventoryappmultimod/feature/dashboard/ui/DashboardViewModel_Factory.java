package com.example.inventoryappmultimod.feature.dashboard.ui;

import com.example.inventoryappmultimod.feature.dashboard.domain.usecase.GetDashboardDataUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetLowStockProductsUseCase;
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<GetDashboardDataUseCase> getDashboardDataUseCaseProvider;

  private final Provider<GetLowStockProductsUseCase> getLowStockProductsUseCaseProvider;

  public DashboardViewModel_Factory(
      Provider<GetDashboardDataUseCase> getDashboardDataUseCaseProvider,
      Provider<GetLowStockProductsUseCase> getLowStockProductsUseCaseProvider) {
    this.getDashboardDataUseCaseProvider = getDashboardDataUseCaseProvider;
    this.getLowStockProductsUseCaseProvider = getLowStockProductsUseCaseProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(getDashboardDataUseCaseProvider.get(), getLowStockProductsUseCaseProvider.get());
  }

  public static DashboardViewModel_Factory create(
      Provider<GetDashboardDataUseCase> getDashboardDataUseCaseProvider,
      Provider<GetLowStockProductsUseCase> getLowStockProductsUseCaseProvider) {
    return new DashboardViewModel_Factory(getDashboardDataUseCaseProvider, getLowStockProductsUseCaseProvider);
  }

  public static DashboardViewModel newInstance(GetDashboardDataUseCase getDashboardDataUseCase,
      GetLowStockProductsUseCase getLowStockProductsUseCase) {
    return new DashboardViewModel(getDashboardDataUseCase, getLowStockProductsUseCase);
  }
}
