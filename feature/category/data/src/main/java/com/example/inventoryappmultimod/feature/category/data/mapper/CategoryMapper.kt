package com.example.inventoryappmultimod.feature.category.data.mapper

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.database.local.entity.CategoryEntity
import com.example.inventoryappmultimod.feature.category.domain.model.Category

fun CategoryEntity.toDomain(): Category = Category(
    id = CategoryId(id),
    businessId = BusinessId(businessId),
    name = name
)

fun Category.toEntity(): CategoryEntity = CategoryEntity(
    id = id.value,
    businessId = businessId.value,
    name = name,
    createdAt = System.currentTimeMillis(),
    remoteId = null,
    syncedAt = null,
    pendingSync = true
)
