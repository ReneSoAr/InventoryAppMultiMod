package com.example.inventoryappmultimod.feature.movement.data.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao
import com.example.inventoryappmultimod.core.database.local.dto.MonthlyProfitEntity
import com.example.inventoryappmultimod.feature.movement.data.mapper.toDomain
import com.example.inventoryappmultimod.feature.movement.data.mapper.toEntity
import com.example.inventoryappmultimod.feature.movement.domain.model.MonthlyProfit
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.movement.domain.model.TopProduct
import com.example.inventoryappmultimod.feature.movement.domain.repository.StockMovementRepository
import com.example.inventoryappmultimod.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class StockMovementRepositoryImpl @Inject constructor(
    private val stockMovementDao: StockMovementDao,
    private val productRepository: ProductRepository
) : StockMovementRepository {

    override fun getByBusinessId(businessId: BusinessId): Flow<List<StockMovement>> =
        stockMovementDao.getByBusinessId(businessId.value).map { list ->
            list.map { entity -> mapWithProduct(entity) }
        }

    override fun getByProductId(productId: ProductId): Flow<List<StockMovement>> =
        stockMovementDao.getByProductId(productId.value).map { list ->
            list.map { entity -> mapWithProduct(entity) }
        }

    override fun getByDateRange(businessId: BusinessId, startDate: Long, endDate: Long): Flow<List<StockMovement>> =
        stockMovementDao.getByDateRange(businessId.value, startDate, endDate).map { list ->
            list.map { entity -> mapWithProduct(entity) }
        }

    override fun getByProductAndDateRange(productId: ProductId, startDate: Long, endDate: Long): Flow<List<StockMovement>> =
        stockMovementDao.getByProductAndDateRange(productId.value, startDate, endDate).map { list ->
            list.map { entity -> mapWithProduct(entity) }
        }

    override fun getRecentMovements(businessId: BusinessId, limit: Int): Flow<List<StockMovement>> =
        stockMovementDao.getRecentMovements(businessId.value, limit).map { list ->
            list.map { entity -> mapWithProduct(entity) }
        }

    private suspend fun mapWithProduct(entity: com.example.inventoryappmultimod.core.database.local.entity.StockMovementEntity): StockMovement {
        val product = productRepository.getById(ProductId(entity.productId)).first()
            ?: throw IllegalStateException("Product not found for movement ${entity.id}")
        return entity.toDomain(product)
    }

    override suspend fun getMonthlyProfits(businessId: BusinessId, startDate: Long, endDate: Long): List<MonthlyProfit> =
        stockMovementDao.getMonthlyProfits(businessId.value, startDate, endDate).map { it.toDomain() }

    override suspend fun getTopSellingProduct(businessId: BusinessId, startDate: Long, endDate: Long): TopProduct? =
        stockMovementDao.getTopSellingProduct(businessId.value, startDate, endDate)?.let {
            TopProduct(productName = it.productName, value = it.totalQuantity ?: 0.0)
        }

    override suspend fun getTopProfitableProduct(businessId: BusinessId, startDate: Long, endDate: Long): TopProduct? =
        stockMovementDao.getTopProfitableProduct(businessId.value, startDate, endDate)?.let {
            TopProduct(productName = it.productName, value = it.totalProfit ?: 0.0)
        }

    override suspend fun insert(movement: StockMovement) {
        stockMovementDao.insert(movement.toEntity())
    }

    override suspend fun update(movement: StockMovement) {
        stockMovementDao.update(movement.toEntity())
    }

    override suspend fun delete(movement: StockMovement) {
        stockMovementDao.delete(movement.toEntity())
    }
}

private fun MonthlyProfitEntity.toDomain(): MonthlyProfit = MonthlyProfit(
    year = year.toInt(),
    month = month.toInt(),
    totalProfit = totalProfit,
    totalSales = totalSales
)
