package com.example.inventoryappmultimod.feature.reports.ui;

import android.content.Context;
import com.example.inventoryappmultimod.feature.reports.domain.usecase.ExportInventoryToPdfUseCase;
import com.example.inventoryappmultimod.feature.reports.domain.usecase.ExportMovementsToExcelUseCase;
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
public final class ReportsViewModel_Factory implements Factory<ReportsViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<ExportInventoryToPdfUseCase> exportInventoryToPdfUseCaseProvider;

  private final Provider<ExportMovementsToExcelUseCase> exportMovementsToExcelUseCaseProvider;

  public ReportsViewModel_Factory(Provider<Context> contextProvider,
      Provider<ExportInventoryToPdfUseCase> exportInventoryToPdfUseCaseProvider,
      Provider<ExportMovementsToExcelUseCase> exportMovementsToExcelUseCaseProvider) {
    this.contextProvider = contextProvider;
    this.exportInventoryToPdfUseCaseProvider = exportInventoryToPdfUseCaseProvider;
    this.exportMovementsToExcelUseCaseProvider = exportMovementsToExcelUseCaseProvider;
  }

  @Override
  public ReportsViewModel get() {
    return newInstance(contextProvider.get(), exportInventoryToPdfUseCaseProvider.get(), exportMovementsToExcelUseCaseProvider.get());
  }

  public static ReportsViewModel_Factory create(Provider<Context> contextProvider,
      Provider<ExportInventoryToPdfUseCase> exportInventoryToPdfUseCaseProvider,
      Provider<ExportMovementsToExcelUseCase> exportMovementsToExcelUseCaseProvider) {
    return new ReportsViewModel_Factory(contextProvider, exportInventoryToPdfUseCaseProvider, exportMovementsToExcelUseCaseProvider);
  }

  public static ReportsViewModel newInstance(Context context,
      ExportInventoryToPdfUseCase exportInventoryToPdfUseCase,
      ExportMovementsToExcelUseCase exportMovementsToExcelUseCase) {
    return new ReportsViewModel(context, exportInventoryToPdfUseCase, exportMovementsToExcelUseCase);
  }
}
