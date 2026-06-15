package com.example.inventoryappmultimod.feature.product.data.repository;

import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao;
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao;
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao;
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
public final class ProductRepositoryImpl_Factory implements Factory<ProductRepositoryImpl> {
  private final Provider<ProductDao> productDaoProvider;

  private final Provider<CategoryDao> categoryDaoProvider;

  private final Provider<BusinessDao> businessDaoProvider;

  public ProductRepositoryImpl_Factory(Provider<ProductDao> productDaoProvider,
      Provider<CategoryDao> categoryDaoProvider, Provider<BusinessDao> businessDaoProvider) {
    this.productDaoProvider = productDaoProvider;
    this.categoryDaoProvider = categoryDaoProvider;
    this.businessDaoProvider = businessDaoProvider;
  }

  @Override
  public ProductRepositoryImpl get() {
    return newInstance(productDaoProvider.get(), categoryDaoProvider.get(), businessDaoProvider.get());
  }

  public static ProductRepositoryImpl_Factory create(Provider<ProductDao> productDaoProvider,
      Provider<CategoryDao> categoryDaoProvider, Provider<BusinessDao> businessDaoProvider) {
    return new ProductRepositoryImpl_Factory(productDaoProvider, categoryDaoProvider, businessDaoProvider);
  }

  public static ProductRepositoryImpl newInstance(ProductDao productDao, CategoryDao categoryDao,
      BusinessDao businessDao) {
    return new ProductRepositoryImpl(productDao, categoryDao, businessDao);
  }
}
