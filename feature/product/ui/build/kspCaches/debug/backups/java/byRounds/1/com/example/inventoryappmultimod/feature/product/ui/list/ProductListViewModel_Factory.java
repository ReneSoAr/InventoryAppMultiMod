package com.example.inventoryappmultimod.feature.product.ui.list;

import com.example.inventoryappmultimod.feature.category.domain.usecase.GetCategoriesUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.DeleteProductUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductsUseCase;
import com.example.inventoryappmultimod.feature.product.domain.usecase.SearchProductsUseCase;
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
public final class ProductListViewModel_Factory implements Factory<ProductListViewModel> {
  private final Provider<GetProductsUseCase> getProductsUseCaseProvider;

  private final Provider<SearchProductsUseCase> searchProductsUseCaseProvider;

  private final Provider<DeleteProductUseCase> deleteProductUseCaseProvider;

  private final Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider;

  public ProductListViewModel_Factory(Provider<GetProductsUseCase> getProductsUseCaseProvider,
      Provider<SearchProductsUseCase> searchProductsUseCaseProvider,
      Provider<DeleteProductUseCase> deleteProductUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider) {
    this.getProductsUseCaseProvider = getProductsUseCaseProvider;
    this.searchProductsUseCaseProvider = searchProductsUseCaseProvider;
    this.deleteProductUseCaseProvider = deleteProductUseCaseProvider;
    this.getCategoriesUseCaseProvider = getCategoriesUseCaseProvider;
  }

  @Override
  public ProductListViewModel get() {
    return newInstance(getProductsUseCaseProvider.get(), searchProductsUseCaseProvider.get(), deleteProductUseCaseProvider.get(), getCategoriesUseCaseProvider.get());
  }

  public static ProductListViewModel_Factory create(
      Provider<GetProductsUseCase> getProductsUseCaseProvider,
      Provider<SearchProductsUseCase> searchProductsUseCaseProvider,
      Provider<DeleteProductUseCase> deleteProductUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider) {
    return new ProductListViewModel_Factory(getProductsUseCaseProvider, searchProductsUseCaseProvider, deleteProductUseCaseProvider, getCategoriesUseCaseProvider);
  }

  public static ProductListViewModel newInstance(GetProductsUseCase getProductsUseCase,
      SearchProductsUseCase searchProductsUseCase, DeleteProductUseCase deleteProductUseCase,
      GetCategoriesUseCase getCategoriesUseCase) {
    return new ProductListViewModel(getProductsUseCase, searchProductsUseCase, deleteProductUseCase, getCategoriesUseCase);
  }
}
