package com.example.inventoryappmultimod.feature.product.ui.detail;

import androidx.lifecycle.SavedStateHandle;
import com.example.inventoryappmultimod.feature.product.domain.usecase.DeleteProductUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByIdUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.SaveProductUseCase;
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
public final class ProductDetailViewModel_Factory implements Factory<ProductDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider;

  private final Provider<DeleteProductUseCase> deleteProductUseCaseProvider;

  private final Provider<SaveProductUseCase> saveProductUseCaseProvider;

  public ProductDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider,
      Provider<DeleteProductUseCase> deleteProductUseCaseProvider,
      Provider<SaveProductUseCase> saveProductUseCaseProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.getProductByIdUseCaseProvider = getProductByIdUseCaseProvider;
    this.deleteProductUseCaseProvider = deleteProductUseCaseProvider;
    this.saveProductUseCaseProvider = saveProductUseCaseProvider;
  }

  @Override
  public ProductDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), getProductByIdUseCaseProvider.get(), deleteProductUseCaseProvider.get(), saveProductUseCaseProvider.get());
  }

  public static ProductDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider,
      Provider<DeleteProductUseCase> deleteProductUseCaseProvider,
      Provider<SaveProductUseCase> saveProductUseCaseProvider) {
    return new ProductDetailViewModel_Factory(savedStateHandleProvider, getProductByIdUseCaseProvider, deleteProductUseCaseProvider, saveProductUseCaseProvider);
  }

  public static ProductDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      GetProductByIdUseCase getProductByIdUseCase, DeleteProductUseCase deleteProductUseCase,
      SaveProductUseCase saveProductUseCase) {
    return new ProductDetailViewModel(savedStateHandle, getProductByIdUseCase, deleteProductUseCase, saveProductUseCase);
  }
}
