package com.example.inventoryappmultimod.feature.movement.domain.model

data class MonthlyProfit(
    val year: Int,
    val month: Int,
    val totalProfit: Double,
    val totalSales: Double
)

data class TopProduct(
    val productName: String,
    val value: Double
)

data class StatisticsResult(
    val monthlyProfits: List<MonthlyProfit>,
    val topSellingProduct: TopProduct?,
    val topProfitableProduct: TopProduct?,
    val bestMonth: MonthlyProfit?,
    val averageMonthlyProfit: Double
)

data class DashboardMetrics(
    val currentMonthProfit: Double,
    val currentMonthSales: Double,
    val inventoryValueAtCost: Double,
    val inventoryValueAtSalePrice: Double,
    val lowStockCount: Int,
    val totalProducts: Int,
    val recentMovements: List<StockMovement>
)
