package com.example.inventoryappmultimod.feature.movement.domain.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.movement.domain.model.MonthlyProfit
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.movement.domain.model.TopProduct
import kotlinx.coroutines.flow.Flow

interface StockMovementRepository {
    fun getByBusinessId(businessId: BusinessId): Flow<List<StockMovement>>
    fun getByProductId(productId: ProductId): Flow<List<StockMovement>>
    fun getByDateRange(businessId: BusinessId, startDate: Long, endDate: Long): Flow<List<StockMovement>>
    fun getByProductAndDateRange(productId: ProductId, startDate: Long, endDate: Long): Flow<List<StockMovement>>
    fun getRecentMovements(businessId: BusinessId, limit: Int): Flow<List<StockMovement>>
    suspend fun getMonthlyProfits(businessId: BusinessId, startDate: Long, endDate: Long): List<MonthlyProfit>
    suspend fun getTopSellingProduct(businessId: BusinessId, startDate: Long, endDate: Long): TopProduct?
    suspend fun getTopProfitableProduct(businessId: BusinessId, startDate: Long, endDate: Long): TopProduct?
    suspend fun insert(movement: StockMovement)
    suspend fun update(movement: StockMovement)
    suspend fun delete(movement: StockMovement)
}
