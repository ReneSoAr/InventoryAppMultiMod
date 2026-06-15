package com.example.inventoryappmultimod.feature.reports.data.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.reports.data.exporter.ExcelMovementExporter
import com.example.inventoryappmultimod.feature.reports.data.exporter.PdfInventoryExporter
import com.example.inventoryappmultimod.feature.reports.domain.repository.ReportRepository
import java.io.File
import javax.inject.Inject

class ReportRepositoryImpl @Inject constructor(
    private val pdfInventoryExporter: PdfInventoryExporter,
    private val excelMovementExporter: ExcelMovementExporter
) : ReportRepository {

    override suspend fun exportInventoryToPdf(
        businessId: BusinessId,
        businessName: String,
        outputDir: File
    ): File = pdfInventoryExporter.export(businessId, businessName, outputDir)

    override suspend fun exportMovementsToExcel(
        businessId: BusinessId,
        businessName: String,
        startDate: Long,
        endDate: Long,
        outputDir: File
    ): File = excelMovementExporter.export(businessId, businessName, startDate, endDate, outputDir)
}
