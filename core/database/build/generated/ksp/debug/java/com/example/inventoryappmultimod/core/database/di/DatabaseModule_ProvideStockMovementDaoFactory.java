package com.example.inventoryappmultimod.core.database.di;

import com.example.inventoryappmultimod.core.database.local.AppDatabase;
import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao;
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
public final class DatabaseModule_ProvideStockMovementDaoFactory implements Factory<StockMovementDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideStockMovementDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public StockMovementDao get() {
    return provideStockMovementDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideStockMovementDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideStockMovementDaoFactory(databaseProvider);
  }

  public static StockMovementDao provideStockMovementDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideStockMovementDao(database));
  }
}
