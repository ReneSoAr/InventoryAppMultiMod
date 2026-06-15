package com.example.inventoryappmultimod.feature.reports.domain.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import java.io.File

interface ReportRepository {
    suspend fun exportInventoryToPdf(businessId: BusinessId, businessName: String, outputDir: File): File
    suspend fun exportMovementsToExcel(
        businessId: BusinessId,
        businessName: String,
        startDate: Long,
        endDate: Long,
        outputDir: File
    ): File
}
