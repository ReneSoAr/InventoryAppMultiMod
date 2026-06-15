package com.example.inventoryappmultimod.feature.reports.data.exporter

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Build
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

class PdfInventoryExporter @Inject constructor(
    @ApplicationContext private val context: Context,
    private val productDao: ProductDao,
    private val categoryDao: CategoryDao
) {
    suspend fun export(
        businessId: BusinessId,
        businessName: String,
        outputDir: File
    ): File = withContext(Dispatchers.IO) {
        val products = productDao.getByBusinessId(businessId.value).first()
        val categories = categoryDao.getByBusinessId(businessId.value).first().associateBy { it.id }

        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val paint = Paint().apply { isAntiAlias = true }

        var y = 50f
        paint.textSize = 18f
        paint.isFakeBoldText = true
        canvas.drawText("Reporte de Inventario", 40f, y, paint)
        y += 25f
        paint.textSize = 12f
        paint.isFakeBoldText = false
        canvas.drawText("Negocio: $businessName", 40f, y, paint)
        y += 18f
        canvas.drawText(
            "Fecha: ${SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())}",
            40f,
            y,
            paint
        )
        y += 30f

        if (products.isEmpty()) {
            canvas.drawText("No hay productos registrados.", 40f, y, paint)
        } else {
            paint.isFakeBoldText = true
            canvas.drawText("Producto", 40f, y, paint)
            canvas.drawText("Categoría", 180f, y, paint)
            canvas.drawText("Stock", 300f, y, paint)
            canvas.drawText("Precio", 360f, y, paint)
            y += 20f
            paint.isFakeBoldText = false

            for (product in products) {
                if (y > 780) {
                    pdfDocument.finishPage(page)
                    val newPage = pdfDocument.startPage(pageInfo)
                    y = 50f
                }
                val categoryName = product.categoryId?.let { categories[it]?.name } ?: "-"
                canvas.drawText(product.name.take(22), 40f, y, paint)
                canvas.drawText(categoryName.take(18), 180f, y, paint)
                canvas.drawText("%.2f".format(product.currentStock), 300f, y, paint)
                canvas.drawText("%.2f".format(product.salePrice), 360f, y, paint)
                y += 16f
            }
        }

        pdfDocument.finishPage(page)

        val file = File(outputDir, "inventory_report_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { pdfDocument.writeTo(it) }
        pdfDocument.close()
        file
    }
}
