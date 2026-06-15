package com.example.inventoryappmultimod.feature.reports.data.exporter;

import com.example.inventoryappmultimod.core.database.local.dao.ProductDao;
import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao;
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
public final class ExcelMovementExporter_Factory implements Factory<ExcelMovementExporter> {
  private final Provider<StockMovementDao> stockMovementDaoProvider;

  private final Provider<ProductDao> productDaoProvider;

  public ExcelMovementExporter_Factory(Provider<StockMovementDao> stockMovementDaoProvider,
      Provider<ProductDao> productDaoProvider) {
    this.stockMovementDaoProvider = stockMovementDaoProvider;
    this.productDaoProvider = productDaoProvider;
  }

  @Override
  public ExcelMovementExporter get() {
    return newInstance(stockMovementDaoProvider.get(), productDaoProvider.get());
  }

  public static ExcelMovementExporter_Factory create(
      Provider<StockMovementDao> stockMovementDaoProvider,
      Provider<ProductDao> productDaoProvider) {
    return new ExcelMovementExporter_Factory(stockMovementDaoProvider, productDaoProvider);
  }

  public static ExcelMovementExporter newInstance(StockMovementDao stockMovementDao,
      ProductDao productDao) {
    return new ExcelMovementExporter(stockMovementDao, productDao);
  }
}
