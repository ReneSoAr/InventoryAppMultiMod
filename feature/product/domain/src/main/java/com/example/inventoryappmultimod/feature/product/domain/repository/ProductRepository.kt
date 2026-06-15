package com.example.inventoryappmultimod.feature.product.domain.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getByBusinessId(businessId: BusinessId): Flow<List<Product>>
    fun getById(id: ProductId): Flow<Product?>
    suspend fun getByBarcode(businessId: BusinessId, barcode: String): Product?
    fun search(businessId: BusinessId, query: String): Flow<List<Product>>
    fun getLowStock(businessId: BusinessId): Flow<List<Product>>
    fun getByCategory(businessId: BusinessId, categoryId: CategoryId): Flow<List<Product>>
    fun getLowStockCount(businessId: BusinessId): Flow<Int>
    fun getInventoryCostValue(businessId: BusinessId): Flow<Double?>
    fun getInventorySaleValue(businessId: BusinessId): Flow<Double?>
    fun getTotalCount(businessId: BusinessId): Flow<Int>
    suspend fun insert(product: Product)
    suspend fun update(product: Product)
    suspend fun delete(product: Product)
    suspend fun deleteById(id: ProductId)
}
