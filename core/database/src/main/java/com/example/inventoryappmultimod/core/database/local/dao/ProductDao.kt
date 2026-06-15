package com.example.inventoryappmultimod.core.database.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.inventoryappmultimod.core.database.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM products WHERE businessId = :businessId ORDER BY name ASC")
    fun getByBusinessId(businessId: String): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    fun getById(id: String): Flow<ProductEntity?>

    @Query("SELECT * FROM products WHERE businessId = :businessId AND barcode = :barcode LIMIT 1")
    suspend fun getByBarcode(businessId: String, barcode: String): ProductEntity?

    @Query(
        """
        SELECT * FROM products
        WHERE businessId = :businessId
        AND (name LIKE '%' || :query || '%' OR barcode LIKE '%' || :query || '%')
        ORDER BY name ASC
        """
    )
    fun search(businessId: String, query: String): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE businessId = :businessId AND currentStock <= minStockAlert ORDER BY name ASC")
    fun getLowStock(businessId: String): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE businessId = :businessId AND categoryId = :categoryId ORDER BY name ASC")
    fun getByCategory(businessId: String, categoryId: String): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: ProductEntity)

    @Update
    suspend fun update(product: ProductEntity)

    @Delete
    suspend fun delete(product: ProductEntity)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("""
        SELECT COUNT(*) FROM products 
        WHERE businessId = :businessId AND currentStock <= minStockAlert
    """)
    fun getLowStockCount(businessId: String): Flow<Int>

    @Query("""
        SELECT SUM(currentStock * weightedAverageCost) FROM products 
        WHERE businessId = :businessId
    """)
    fun getInventoryCostValue(businessId: String): Flow<Double?>

    @Query("""
        SELECT SUM(currentStock * salePrice) FROM products 
        WHERE businessId = :businessId
    """)
    fun getInventorySaleValue(businessId: String): Flow<Double?>

    @Query("SELECT COUNT(*) FROM products WHERE businessId = :businessId")
    fun getTotalCount(businessId: String): Flow<Int>
}
