package com.example.inventoryappmultimod.feature.barcode.ui;

import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByBarcodeUseCase;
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
public final class BarcodeScannerViewModel_Factory implements Factory<BarcodeScannerViewModel> {
  private final Provider<GetProductByBarcodeUseCase> getProductByBarcodeUseCaseProvider;

  public BarcodeScannerViewModel_Factory(
      Provider<GetProductByBarcodeUseCase> getProductByBarcodeUseCaseProvider) {
    this.getProductByBarcodeUseCaseProvider = getProductByBarcodeUseCaseProvider;
  }

  @Override
  public BarcodeScannerViewModel get() {
    return newInstance(getProductByBarcodeUseCaseProvider.get());
  }

  public static BarcodeScannerViewModel_Factory create(
      Provider<GetProductByBarcodeUseCase> getProductByBarcodeUseCaseProvider) {
    return new BarcodeScannerViewModel_Factory(getProductByBarcodeUseCaseProvider);
  }

  public static BarcodeScannerViewModel newInstance(
      GetProductByBarcodeUseCase getProductByBarcodeUseCase) {
    return new BarcodeScannerViewModel(getProductByBarcodeUseCase);
  }
}
