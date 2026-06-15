package com.example.inventoryappmultimod.feature.movement.data.mapper

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.StockMovementId
import com.example.inventoryappmultimod.core.database.local.entity.StockMovementEntity
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.product.domain.model.Product

fun StockMovementEntity.toDomain(product: Product): StockMovement = StockMovement(
    id = StockMovementId(id),
    businessId = BusinessId(businessId),
    product = product,
    type = MovementType.valueOf(type),
    quantity = quantity,
    unitCostAtMoment = unitCostAtMoment,
    unitSalePriceAtMoment = unitSalePriceAtMoment,
    totalProfit = totalProfit,
    date = date,
    note = note
)

fun StockMovement.toEntity(): StockMovementEntity = StockMovementEntity(
    id = id.value,
    businessId = businessId.value,
    productId = product.id.value,
    type = type.name,
    quantity = quantity,
    unitCostAtMoment = unitCostAtMoment,
    unitSalePriceAtMoment = unitSalePriceAtMoment,
    totalProfit = totalProfit,
    date = date,
    note = note,
    createdAt = System.currentTimeMillis(),
    remoteId = null,
    syncedAt = null,
    pendingSync = true
)
