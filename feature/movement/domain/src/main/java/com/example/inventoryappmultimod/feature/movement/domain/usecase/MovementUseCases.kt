package com.example.inventoryappmultimod.feature.movement.domain.usecase

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.core.common.StockMovementId
import com.example.inventoryappmultimod.core.common.transaction.TransactionRunner
import com.example.inventoryappmultimod.feature.movement.domain.model.DashboardMetrics
import com.example.inventoryappmultimod.feature.movement.domain.model.MonthlyProfit
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StatisticsResult
import com.example.inventoryappmultimod.feature.movement.domain.model.StockCalculator
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.product.domain.repository.ProductRepository
import com.example.inventoryappmultimod.feature.movement.domain.repository.StockMovementRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import java.util.Calendar
import java.util.UUID
import javax.inject.Inject

class GetStockMovementsUseCase @Inject constructor(
    private val movementRepository: StockMovementRepository
) {
    operator fun invoke(
        businessId: BusinessId,
        productId: ProductId? = null,
        startDate: Long? = null,
        endDate: Long? = null
    ): Flow<List<StockMovement>> {
        return when {
            productId != null && startDate != null && endDate != null -> {
                movementRepository.getByProductAndDateRange(productId, startDate, endDate)
            }
            startDate != null && endDate != null -> {
                movementRepository.getByDateRange(businessId, startDate, endDate)
            }
            productId != null -> {
                movementRepository.getByProductId(productId)
            }
            else -> {
                movementRepository.getByBusinessId(businessId)
            }
        }
    }
}

class RecordStockMovementUseCase @Inject constructor(
    private val productRepository: ProductRepository,
    private val movementRepository: StockMovementRepository,
    private val transactionRunner: TransactionRunner
) {
    suspend operator fun invoke(
        businessId: BusinessId,
        productId: ProductId,
        type: MovementType,
        quantity: Double,
        entryCost: Double? = null,
        salePrice: Double? = null,
        note: String? = null
    ): Result<Unit> = runCatching {
        val product = productRepository.getById(productId).first()
            ?: throw IllegalArgumentException("Producto no encontrado")

        when (type) {
            MovementType.IN -> {
                require(quantity > 0) { "La cantidad debe ser mayor a 0" }
                require(entryCost != null && entryCost >= 0) { "El costo debe ser mayor o igual a 0" }

                val newWAC = StockCalculator.calculateNewWeightedAverageCost(
                    currentStock = product.currentStock,
                    currentWeightedAverageCost = product.weightedAverageCost,
                    quantity = quantity,
                    entryCost = entryCost
                )

                val updatedProduct = product.copy(
                    currentStock = product.currentStock + quantity,
                    weightedAverageCost = newWAC,
                    updatedAt = System.currentTimeMillis()
                )

                val movement = StockMovement(
                    id = StockMovementId(UUID.randomUUID().toString()),
                    businessId = businessId,
                    product = updatedProduct,
                    type = MovementType.IN,
                    quantity = quantity,
                    unitCostAtMoment = newWAC,
                    unitSalePriceAtMoment = 0.0,
                    totalProfit = 0.0,
                    date = System.currentTimeMillis(),
                    note = note
                )

                transactionRunner.runInTransaction {
                    productRepository.update(updatedProduct)
                    movementRepository.insert(movement)
                }
            }
            MovementType.OUT -> {
                require(quantity > 0) { "La cantidad debe ser mayor a 0" }
                require(product.currentStock >= quantity) { "Stock insuficiente" }

                val effectiveSalePrice = salePrice ?: product.salePrice
                val profit = StockCalculator.calculateProfit(
                    quantity = quantity,
                    salePrice = effectiveSalePrice,
                    weightedAverageCost = product.weightedAverageCost
                )

                val updatedProduct = product.copy(
                    currentStock = product.currentStock - quantity,
                    updatedAt = System.currentTimeMillis()
                )

                val movement = StockMovement(
                    id = StockMovementId(UUID.randomUUID().toString()),
                    businessId = businessId,
                    product = updatedProduct,
                    type = MovementType.OUT,
                    quantity = quantity,
                    unitCostAtMoment = product.weightedAverageCost,
                    unitSalePriceAtMoment = effectiveSalePrice,
                    totalProfit = profit,
                    date = System.currentTimeMillis(),
                    note = note
                )

                transactionRunner.runInTransaction {
                    productRepository.update(updatedProduct)
                    movementRepository.insert(movement)
                }
            }
        }
    }
}

class GetDashboardMetricsUseCase @Inject constructor(
    private val productRepository: ProductRepository,
    private val movementRepository: StockMovementRepository
) {
    operator fun invoke(businessId: BusinessId): Flow<DashboardMetrics> = flow {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        val startOfMonth = calendar.timeInMillis
        val now = System.currentTimeMillis()

        val monthlyProfits = movementRepository.getMonthlyProfits(businessId, startOfMonth, now)
        val currentMonthProfit = monthlyProfits.sumOf { it.totalProfit }
        val currentMonthSales = monthlyProfits.sumOf { it.totalSales }

        val products = productRepository.getByBusinessId(businessId).first()
        val lowStockCount = products.count { it.currentStock <= it.minStockAlert }
        val totalProducts = products.size
        val inventoryValueAtCost = products.sumOf { it.currentStock * it.weightedAverageCost }
        val inventoryValueAtSalePrice = products.sumOf { it.currentStock * it.salePrice }

        val recentMovements = movementRepository.getRecentMovements(businessId, 10).first()

        emit(
            DashboardMetrics(
                currentMonthProfit = currentMonthProfit,
                currentMonthSales = currentMonthSales,
                inventoryValueAtCost = inventoryValueAtCost,
                inventoryValueAtSalePrice = inventoryValueAtSalePrice,
                lowStockCount = lowStockCount,
                totalProducts = totalProducts,
                recentMovements = recentMovements
            )
        )
    }
}

class GetStatisticsUseCase @Inject constructor(
    private val movementRepository: StockMovementRepository
) {
    suspend operator fun invoke(
        businessId: BusinessId,
        monthsBack: Int
    ): StatisticsResult {
        val calendar = Calendar.getInstance()
        val endDate = calendar.timeInMillis
        calendar.add(Calendar.MONTH, -monthsBack)
        val startDate = calendar.timeInMillis

        val monthlyProfits = movementRepository.getMonthlyProfits(businessId, startDate, endDate)
            .sortedBy { it.year * 100 + it.month }

        val topSellingProduct = movementRepository.getTopSellingProduct(businessId, startDate, endDate)
        val topProfitableProduct = movementRepository.getTopProfitableProduct(businessId, startDate, endDate)

        val bestMonth = monthlyProfits.maxByOrNull { it.totalProfit }
        val averageMonthlyProfit = if (monthlyProfits.isNotEmpty()) {
            monthlyProfits.sumOf { it.totalProfit } / monthlyProfits.size
        } else 0.0

        return StatisticsResult(
            monthlyProfits = monthlyProfits,
            topSellingProduct = topSellingProduct,
            topProfitableProduct = topProfitableProduct,
            bestMonth = bestMonth,
            averageMonthlyProfit = averageMonthlyProfit
        )
    }
}

class GetMonthlyProfitsUseCase @Inject constructor(
    private val movementRepository: StockMovementRepository
) {
    suspend operator fun invoke(businessId: BusinessId): List<MonthlyProfit> {
        val calendar = Calendar.getInstance()
        val endDate = calendar.timeInMillis
        calendar.add(Calendar.YEAR, -1)
        val startDate = calendar.timeInMillis

        return movementRepository.getMonthlyProfits(businessId, startDate, endDate)
    }
}
