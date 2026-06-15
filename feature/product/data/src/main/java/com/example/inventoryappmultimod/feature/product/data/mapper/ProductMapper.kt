package com.example.inventoryappmultimod.feature.product.data.mapper

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.core.database.local.entity.ProductEntity
import com.example.inventoryappmultimod.feature.category.domain.model.Category
import com.example.inventoryappmultimod.feature.product.domain.model.Product

fun ProductEntity.toDomain(category: Category? = null): Product = Product(
    id = ProductId(id),
    businessId = BusinessId(businessId),
    name = name,
    description = description,
    barcode = barcode,
    category = category,
    salePrice = salePrice,
    weightedAverageCost = weightedAverageCost,
    currentStock = currentStock,
    minStockAlert = minStockAlert,
    photoUri = photoUri,
    photoCropX = photoCropX,
    photoCropY = photoCropY,
    photoCropScale = photoCropScale,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun Product.toEntity(): ProductEntity = ProductEntity(
    id = id.value,
    businessId = businessId.value,
    name = name,
    description = description,
    barcode = barcode,
    categoryId = category?.id?.value,
    salePrice = salePrice,
    weightedAverageCost = weightedAverageCost,
    currentStock = currentStock,
    minStockAlert = minStockAlert,
    photoUri = photoUri,
    photoCropX = photoCropX,
    photoCropY = photoCropY,
    photoCropScale = photoCropScale,
    createdAt = createdAt,
    updatedAt = updatedAt,
    remoteId = null,
    syncedAt = null,
    pendingSync = true
)
