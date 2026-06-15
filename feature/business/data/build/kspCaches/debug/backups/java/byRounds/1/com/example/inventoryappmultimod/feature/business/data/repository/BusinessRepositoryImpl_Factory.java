package com.example.inventoryappmultimod.feature.business.data.repository;

import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao;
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
public final class BusinessRepositoryImpl_Factory implements Factory<BusinessRepositoryImpl> {
  private final Provider<BusinessDao> businessDaoProvider;

  public BusinessRepositoryImpl_Factory(Provider<BusinessDao> businessDaoProvider) {
    this.businessDaoProvider = businessDaoProvider;
  }

  @Override
  public BusinessRepositoryImpl get() {
    return newInstance(businessDaoProvider.get());
  }

  public static BusinessRepositoryImpl_Factory create(Provider<BusinessDao> businessDaoProvider) {
    return new BusinessRepositoryImpl_Factory(businessDaoProvider);
  }

  public static BusinessRepositoryImpl newInstance(BusinessDao businessDao) {
    return new BusinessRepositoryImpl(businessDao);
  }
}
