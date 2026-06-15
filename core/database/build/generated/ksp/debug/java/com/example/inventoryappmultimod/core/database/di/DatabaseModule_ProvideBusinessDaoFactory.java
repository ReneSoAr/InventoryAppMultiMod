package com.example.inventoryappmultimod.core.database.di;

import com.example.inventoryappmultimod.core.database.local.AppDatabase;
import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideBusinessDaoFactory implements Factory<BusinessDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideBusinessDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public BusinessDao get() {
    return provideBusinessDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideBusinessDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideBusinessDaoFactory(databaseProvider);
  }

  public static BusinessDao provideBusinessDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideBusinessDao(database));
  }
}
