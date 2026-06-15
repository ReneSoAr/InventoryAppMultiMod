package com.example.inventoryappmultimod.feature.movement.data.repository;

import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao;
import com.example.inventoryappmultimod.feature.product.domain.repository.ProductRepository;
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
public final class StockMovementRepositoryImpl_Factory implements Factory<StockMovementRepositoryImpl> {
  private final Provider<StockMovementDao> stockMovementDaoProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  public StockMovementRepositoryImpl_Factory(Provider<StockMovementDao> stockMovementDaoProvider,
      Provider<ProductRepository> productRepositoryProvider) {
    this.stockMovementDaoProvider = stockMovementDaoProvider;
    this.productRepositoryProvider = productRepositoryProvider;
  }

  @Override
  public StockMovementRepositoryImpl get() {
    return newInstance(stockMovementDaoProvider.get(), productRepositoryProvider.get());
  }

  public static StockMovementRepositoryImpl_Factory create(
      Provider<StockMovementDao> stockMovementDaoProvider,
      Provider<ProductRepository> productRepositoryProvider) {
    return new StockMovementRepositoryImpl_Factory(stockMovementDaoProvider, productRepositoryProvider);
  }

  public static StockMovementRepositoryImpl newInstance(StockMovementDao stockMovementDao,
      ProductRepository productRepository) {
    return new StockMovementRepositoryImpl(stockMovementDao, productRepository);
  }
}
