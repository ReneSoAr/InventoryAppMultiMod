package com.example.inventoryappmultimod.feature.movement.ui.stock;

import androidx.lifecycle.SavedStateHandle;
import com.example.inventoryappmultimod.feature.movement.domain.usecase.RecordStockMovementUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByBarcodeUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByIdUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductsUseCase;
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
public final class StockMovementViewModel_Factory implements Factory<StockMovementViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<RecordStockMovementUseCase> recordStockMovementUseCaseProvider;

  private final Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider;

  private final Provider<GetProductsUseCase> getProductsUseCaseProvider;

  private final Provider<GetProductByBarcodeUseCase> getProductByBarcodeUseCaseProvider;

  public StockMovementViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<RecordStockMovementUseCase> recordStockMovementUseCaseProvider,
      Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider,
      Provider<GetProductsUseCase> getProductsUseCaseProvider,
      Provider<GetProductByBarcodeUseCase> getProductByBarcodeUseCaseProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.recordStockMovementUseCaseProvider = recordStockMovementUseCaseProvider;
    this.getProductByIdUseCaseProvider = getProductByIdUseCaseProvider;
    this.getProductsUseCaseProvider = getProductsUseCaseProvider;
    this.getProductByBarcodeUseCaseProvider = getProductByBarcodeUseCaseProvider;
  }

  @Override
  public StockMovementViewModel get() {
    return newInstance(savedStateHandleProvider.get(), recordStockMovementUseCaseProvider.get(), getProductByIdUseCaseProvider.get(), getProductsUseCaseProvider.get(), getProductByBarcodeUseCaseProvider.get());
  }

  public static StockMovementViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<RecordStockMovementUseCase> recordStockMovementUseCaseProvider,
      Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider,
      Provider<GetProductsUseCase> getProductsUseCaseProvider,
      Provider<GetProductByBarcodeUseCase> getProductByBarcodeUseCaseProvider) {
    return new StockMovementViewModel_Factory(savedStateHandleProvider, recordStockMovementUseCaseProvider, getProductByIdUseCaseProvider, getProductsUseCaseProvider, getProductByBarcodeUseCaseProvider);
  }

  public static StockMovementViewModel newInstance(SavedStateHandle savedStateHandle,
      RecordStockMovementUseCase recordStockMovementUseCase,
      GetProductByIdUseCase getProductByIdUseCase, GetProductsUseCase getProductsUseCase,
      GetProductByBarcodeUseCase getProductByBarcodeUseCase) {
    return new StockMovementViewModel(savedStateHandle, recordStockMovementUseCase, getProductByIdUseCase, getProductsUseCase, getProductByBarcodeUseCase);
  }
}
