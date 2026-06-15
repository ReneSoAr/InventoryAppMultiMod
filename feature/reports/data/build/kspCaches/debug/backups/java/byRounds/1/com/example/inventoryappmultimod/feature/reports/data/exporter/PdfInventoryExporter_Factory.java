package com.example.inventoryappmultimod.feature.reports.data.exporter;

import android.content.Context;
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao;
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class PdfInventoryExporter_Factory implements Factory<PdfInventoryExporter> {
  private final Provider<Context> contextProvider;

  private final Provider<ProductDao> productDaoProvider;

  private final Provider<CategoryDao> categoryDaoProvider;

  public PdfInventoryExporter_Factory(Provider<Context> contextProvider,
      Provider<ProductDao> productDaoProvider, Provider<CategoryDao> categoryDaoProvider) {
    this.contextProvider = contextProvider;
    this.productDaoProvider = productDaoProvider;
    this.categoryDaoProvider = categoryDaoProvider;
  }

  @Override
  public PdfInventoryExporter get() {
    return newInstance(contextProvider.get(), productDaoProvider.get(), categoryDaoProvider.get());
  }

  public static PdfInventoryExporter_Factory create(Provider<Context> contextProvider,
      Provider<ProductDao> productDaoProvider, Provider<CategoryDao> categoryDaoProvider) {
    return new PdfInventoryExporter_Factory(contextProvider, productDaoProvider, categoryDaoProvider);
  }

  public static PdfInventoryExporter newInstance(Context context, ProductDao productDao,
      CategoryDao categoryDao) {
    return new PdfInventoryExporter(context, productDao, categoryDao);
  }
}
