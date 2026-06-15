package com.example.inventoryappmultimod.feature.business.domain.model

import com.example.inventoryappmultimod.core.common.BusinessId

data class Business(
    val id: BusinessId,
    val name: String,
    val description: String?,
    val currencySymbol: String
)
