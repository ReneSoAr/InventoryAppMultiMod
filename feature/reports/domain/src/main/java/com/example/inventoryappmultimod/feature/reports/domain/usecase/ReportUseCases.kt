package com.example.inventoryappmultimod.feature.reports.domain.usecase

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.reports.domain.repository.ReportRepository
import java.io.File
import javax.inject.Inject

class ExportInventoryToPdfUseCase @Inject constructor(
    private val reportRepository: ReportRepository
) {
    suspend operator fun invoke(
        businessId: BusinessId,
        businessName: String,
        outputDir: File
    ): Result<File> {
        return try {
            val file = reportRepository.exportInventoryToPdf(businessId, businessName, outputDir)
            Result.success(file)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

class ExportMovementsToExcelUseCase @Inject constructor(
    private val reportRepository: ReportRepository
) {
    suspend operator fun invoke(
        businessId: BusinessId,
        businessName: String,
        startDate: Long,
        endDate: Long,
        outputDir: File
    ): Result<File> {
        return try {
            val file = reportRepository.exportMovementsToExcel(businessId, businessName, startDate, endDate, outputDir)
            Result.success(file)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
