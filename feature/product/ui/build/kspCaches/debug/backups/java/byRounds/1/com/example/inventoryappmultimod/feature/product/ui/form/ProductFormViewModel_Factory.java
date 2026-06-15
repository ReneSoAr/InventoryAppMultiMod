package com.example.inventoryappmultimod.feature.product.ui.form;

import androidx.lifecycle.SavedStateHandle;
import com.example.inventoryappmultimod.feature.category.domain.usecase.GetCategoriesUseCase;
import com.example.inventoryappmultimod.feature.category.domain.usecase.SaveCategoryUseCase;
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
public final class ProductFormViewModel_Factory implements Factory<ProductFormViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider;

  private final Provider<SaveProductUseCase> saveProductUseCaseProvider;

  private final Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider;

  private final Provider<SaveCategoryUseCase> saveCategoryUseCaseProvider;

  public ProductFormViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider,
      Provider<SaveProductUseCase> saveProductUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider,
      Provider<SaveCategoryUseCase> saveCategoryUseCaseProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.getProductByIdUseCaseProvider = getProductByIdUseCaseProvider;
    this.saveProductUseCaseProvider = saveProductUseCaseProvider;
    this.getCategoriesUseCaseProvider = getCategoriesUseCaseProvider;
    this.saveCategoryUseCaseProvider = saveCategoryUseCaseProvider;
  }

  @Override
  public ProductFormViewModel get() {
    return newInstance(savedStateHandleProvider.get(), getProductByIdUseCaseProvider.get(), saveProductUseCaseProvider.get(), getCategoriesUseCaseProvider.get(), saveCategoryUseCaseProvider.get());
  }

  public static ProductFormViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetProductByIdUseCase> getProductByIdUseCaseProvider,
      Provider<SaveProductUseCase> saveProductUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider,
      Provider<SaveCategoryUseCase> saveCategoryUseCaseProvider) {
    return new ProductFormViewModel_Factory(savedStateHandleProvider, getProductByIdUseCaseProvider, saveProductUseCaseProvider, getCategoriesUseCaseProvider, saveCategoryUseCaseProvider);
  }

  public static ProductFormViewModel newInstance(SavedStateHandle savedStateHandle,
      GetProductByIdUseCase getProductByIdUseCase, SaveProductUseCase saveProductUseCase,
      GetCategoriesUseCase getCategoriesUseCase, SaveCategoryUseCase saveCategoryUseCase) {
    return new ProductFormViewModel(savedStateHandle, getProductByIdUseCase, saveProductUseCase, getCategoriesUseCase, saveCategoryUseCase);
  }
}
