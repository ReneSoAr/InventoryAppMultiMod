package com.example.inventoryappmultimod.feature.reports.data.exporter

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao
import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

class ExcelMovementExporter @Inject constructor(
    private val stockMovementDao: StockMovementDao,
    private val productDao: ProductDao
) {
    suspend fun export(
        businessId: BusinessId,
        businessName: String,
        startDate: Long,
        endDate: Long,
        outputDir: File
    ): File = withContext(Dispatchers.IO) {
        val movements = stockMovementDao.getByDateRange(businessId.value, startDate, endDate).first()
        val products = productDao.getByBusinessId(businessId.value).first().associateBy { it.id }

        val workbook = HSSFWorkbook()
        val sheet = workbook.createSheet("Movimientos")

        var rowIdx = 0
        val headerRow = sheet.createRow(rowIdx++)
        headerRow.createCell(0).setCellValue("Reporte de Movimientos")
        val infoRow = sheet.createRow(rowIdx++)
        infoRow.createCell(0).setCellValue("Negocio: $businessName")
        infoRow.createCell(1).setCellValue(
            "Fecha: ${SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())}"
        )
        rowIdx++

        val columnRow = sheet.createRow(rowIdx++)
        columnRow.createCell(0).setCellValue("Fecha")
        columnRow.createCell(1).setCellValue("Producto")
        columnRow.createCell(2).setCellValue("Tipo")
        columnRow.createCell(3).setCellValue("Cantidad")
        columnRow.createCell(4).setCellValue("Costo Unit.")
        columnRow.createCell(5).setCellValue("Precio Unit.")
        columnRow.createCell(6).setCellValue("Ganancia")
        columnRow.createCell(7).setCellValue("Nota")

        val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        for (movement in movements) {
            val row = sheet.createRow(rowIdx++)
            row.createCell(0).setCellValue(dateFormat.format(Date(movement.date)))
            row.createCell(1).setCellValue(products[movement.productId]?.name ?: movement.productId)
            row.createCell(2).setCellValue(movement.type)
            row.createCell(3).setCellValue(movement.quantity)
            row.createCell(4).setCellValue(movement.unitCostAtMoment)
            row.createCell(5).setCellValue(movement.unitSalePriceAtMoment)
            row.createCell(6).setCellValue(movement.totalProfit)
            row.createCell(7).setCellValue(movement.note ?: "")
        }

        for (i in 0..7) sheet.autoSizeColumn(i)

        val file = File(outputDir, "movements_report_${System.currentTimeMillis()}.xls")
        FileOutputStream(file).use { workbook.write(it) }
        workbook.close()
        file
    }
}
