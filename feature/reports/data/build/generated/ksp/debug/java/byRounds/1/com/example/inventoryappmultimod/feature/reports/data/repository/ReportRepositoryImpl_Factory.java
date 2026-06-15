package com.example.inventoryappmultimod.feature.reports.data.repository;

import com.example.inventoryappmultimod.feature.reports.data.exporter.ExcelMovementExporter;
import com.example.inventoryappmultimod.feature.reports.data.exporter.PdfInventoryExporter;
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
public final class ReportRepositoryImpl_Factory implements Factory<ReportRepositoryImpl> {
  private final Provider<PdfInventoryExporter> pdfInventoryExporterProvider;

  private final Provider<ExcelMovementExporter> excelMovementExporterProvider;

  public ReportRepositoryImpl_Factory(Provider<PdfInventoryExporter> pdfInventoryExporterProvider,
      Provider<ExcelMovementExporter> excelMovementExporterProvider) {
    this.pdfInventoryExporterProvider = pdfInventoryExporterProvider;
    this.excelMovementExporterProvider = excelMovementExporterProvider;
  }

  @Override
  public ReportRepositoryImpl get() {
    return newInstance(pdfInventoryExporterProvider.get(), excelMovementExporterProvider.get());
  }

  public static ReportRepositoryImpl_Factory create(
      Provider<PdfInventoryExporter> pdfInventoryExporterProvider,
      Provider<ExcelMovementExporter> excelMovementExporterProvider) {
    return new ReportRepositoryImpl_Factory(pdfInventoryExporterProvider, excelMovementExporterProvider);
  }

  public static ReportRepositoryImpl newInstance(PdfInventoryExporter pdfInventoryExporter,
      ExcelMovementExporter excelMovementExporter) {
    return new ReportRepositoryImpl(pdfInventoryExporter, excelMovementExporter);
  }
}
