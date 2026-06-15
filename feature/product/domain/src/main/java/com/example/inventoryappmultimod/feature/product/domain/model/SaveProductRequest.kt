package com.example.inventoryappmultimod.feature.product.domain.model

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.category.domain.model.Category

data class SaveProductRequest(
    val id: ProductId?,
    val businessId: BusinessId,
    val name: String,
    val description: String?,
    val barcode: String?,
    val category: Category?,
    val salePrice: Double,
    val minStockAlert: Double,
    val photoUri: String?,
    val photoCropX: Float?,
    val photoCropY: Float?,
    val photoCropScale: Float?
)
