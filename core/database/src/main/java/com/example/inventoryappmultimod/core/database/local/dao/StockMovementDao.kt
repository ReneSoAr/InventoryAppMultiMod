package com.example.inventoryappmultimod.core.database.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.inventoryappmultimod.core.database.local.dto.MonthlyProfitEntity
import com.example.inventoryappmultimod.core.database.local.dto.TopProductDto
import com.example.inventoryappmultimod.core.database.local.entity.StockMovementEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StockMovementDao {
    @Query("SELECT * FROM stock_movements WHERE businessId = :businessId ORDER BY date DESC")
    fun getByBusinessId(businessId: String): Flow<List<StockMovementEntity>>

    @Query("SELECT * FROM stock_movements WHERE productId = :productId ORDER BY date DESC")
    fun getByProductId(productId: String): Flow<List<StockMovementEntity>>

    @Query(
        """
        SELECT * FROM stock_movements 
        WHERE businessId = :businessId 
        AND date BETWEEN :startDate AND :endDate
        ORDER BY date DESC
        """
    )
    fun getByDateRange(
        businessId: String,
        startDate: Long,
        endDate: Long
    ): Flow<List<StockMovementEntity>>

    @Query(
        """
        SELECT * FROM stock_movements 
        WHERE productId = :productId 
        AND date BETWEEN :startDate AND :endDate
        ORDER BY date DESC
        """
    )
    fun getByProductAndDateRange(
        productId: String,
        startDate: Long,
        endDate: Long
    ): Flow<List<StockMovementEntity>>

    @Query(
        """
        SELECT 
            strftime('%Y', date / 1000, 'unixepoch') as year,
            strftime('%m', date / 1000, 'unixepoch') as month,
            SUM(totalProfit) as totalProfit,
            SUM(quantity * unitSalePriceAtMoment) as totalSales
        FROM stock_movements
        WHERE businessId = :businessId AND type = 'OUT'
        AND date >= :startDate AND date <= :endDate
        GROUP BY year, month
        ORDER BY year DESC, month DESC
        """
    )
    suspend fun getMonthlyProfits(
        businessId: String,
        startDate: Long,
        endDate: Long
    ): List<MonthlyProfitEntity>

    @Query(
        """
        SELECT * FROM stock_movements
        WHERE businessId = :businessId
        ORDER BY date DESC
        LIMIT :limit
        """
    )
    fun getRecentMovements(businessId: String, limit: Int): Flow<List<StockMovementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movement: StockMovementEntity)

    @Update
    suspend fun update(movement: StockMovementEntity)

    @Delete
    suspend fun delete(movement: StockMovementEntity)

    @Query("""
        SELECT p.name as productName, SUM(sm.quantity) as totalQuantity, NULL as totalProfit
        FROM stock_movements sm
        INNER JOIN products p ON sm.productId = p.id
        WHERE sm.businessId = :businessId AND sm.type = 'OUT'
        AND sm.date >= :startDate AND sm.date <= :endDate
        GROUP BY sm.productId
        ORDER BY totalQuantity DESC
        LIMIT 1
    """)
    suspend fun getTopSellingProduct(
        businessId: String,
        startDate: Long,
        endDate: Long
    ): TopProductDto?

    @Query("""
        SELECT p.name as productName, NULL as totalQuantity, SUM(sm.totalProfit) as totalProfit
        FROM stock_movements sm
        INNER JOIN products p ON sm.productId = p.id
        WHERE sm.businessId = :businessId AND sm.type = 'OUT'
        AND sm.date >= :startDate AND sm.date <= :endDate
        GROUP BY sm.productId
        ORDER BY totalProfit DESC
        LIMIT 1
    """)
    suspend fun getTopProfitableProduct(
        businessId: String,
        startDate: Long,
        endDate: Long
    ): TopProductDto?
}
