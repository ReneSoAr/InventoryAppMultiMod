package com.example.inventoryappmultimod.core.database.local.dto

data class MonthlyProfitEntity(
    val year: String,
    val month: String,
    val totalProfit: Double,
    val totalSales: Double
)
