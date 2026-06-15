package com.example.inventoryappmultimod.feature.movement.domain.model

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.StockMovementId
import com.example.inventoryappmultimod.feature.product.domain.model.Product

data class StockMovement(
    val id: StockMovementId,
    val businessId: BusinessId,
    val product: Product,
    val type: MovementType,
    val quantity: Double,
    val unitCostAtMoment: Double,
    val unitSalePriceAtMoment: Double,
    val totalProfit: Double,
    val date: Long,
    val note: String?
)
