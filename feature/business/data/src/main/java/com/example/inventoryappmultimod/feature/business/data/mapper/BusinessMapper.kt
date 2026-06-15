package com.example.inventoryappmultimod.feature.business.data.mapper

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.database.local.entity.BusinessEntity
import com.example.inventoryappmultimod.feature.business.domain.model.Business

fun BusinessEntity.toDomain(): Business = Business(
    id = BusinessId(id),
    name = name,
    description = description,
    currencySymbol = currencySymbol
)

fun Business.toEntity(): BusinessEntity = BusinessEntity(
    id = id.value,
    name = name,
    description = description,
    currencySymbol = currencySymbol,
    createdAt = System.currentTimeMillis(),
    remoteId = null,
    syncedAt = null,
    pendingSync = true
)
