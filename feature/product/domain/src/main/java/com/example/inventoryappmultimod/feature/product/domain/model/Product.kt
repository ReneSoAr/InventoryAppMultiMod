package com.example.inventoryappmultimod.feature.product.domain.model

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.category.domain.model.Category

data class Product(
    val id: ProductId,
    val businessId: BusinessId,
    val name: String,
    val description: String?,
    val barcode: String?,
    val category: Category?,
    val salePrice: Double,
    val weightedAverageCost: Double,
    val currentStock: Double,
    val minStockAlert: Double,
    val photoUri: String?,
    val photoCropX: Float? = null,
    val photoCropY: Float? = null,
    val photoCropScale: Float? = null,
    val createdAt: Long,
    val updatedAt: Long
)
