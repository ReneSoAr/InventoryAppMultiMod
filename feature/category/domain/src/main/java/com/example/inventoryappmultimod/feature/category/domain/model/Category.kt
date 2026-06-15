package com.example.inventoryappmultimod.feature.category.domain.model

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId

data class Category(
    val id: CategoryId,
    val businessId: BusinessId,
    val name: String
)
