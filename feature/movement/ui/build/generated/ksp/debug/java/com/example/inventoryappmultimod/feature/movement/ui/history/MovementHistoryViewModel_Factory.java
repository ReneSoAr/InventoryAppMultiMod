package com.example.inventoryappmultimod.feature.movement.ui.history;

import com.example.inventoryappmultimod.feature.movement.domain.usecase.GetStockMovementsUseCase;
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
public final class MovementHistoryViewModel_Factory implements Factory<MovementHistoryViewModel> {
  private final Provider<GetStockMovementsUseCase> getStockMovementsUseCaseProvider;

  public MovementHistoryViewModel_Factory(
      Provider<GetStockMovementsUseCase> getStockMovementsUseCaseProvider) {
    this.getStockMovementsUseCaseProvider = getStockMovementsUseCaseProvider;
  }

  @Override
  public MovementHistoryViewModel get() {
    return newInstance(getStockMovementsUseCaseProvider.get());
  }

  public static MovementHistoryViewModel_Factory create(
      Provider<GetStockMovementsUseCase> getStockMovementsUseCaseProvider) {
    return new MovementHistoryViewModel_Factory(getStockMovementsUseCaseProvider);
  }

  public static MovementHistoryViewModel newInstance(
      GetStockMovementsUseCase getStockMovementsUseCase) {
    return new MovementHistoryViewModel(getStockMovementsUseCase);
  }
}
