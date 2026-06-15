package com.example.inventoryappmultimod.feature.product.data.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao
import com.example.inventoryappmultimod.core.database.local.entity.BusinessEntity
import com.example.inventoryappmultimod.feature.category.data.mapper.toDomain
import com.example.inventoryappmultimod.feature.product.data.mapper.toDomain
import com.example.inventoryappmultimod.feature.product.data.mapper.toEntity
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val productDao: ProductDao,
    private val categoryDao: CategoryDao,
    private val businessDao: BusinessDao
) : ProductRepository {

    override fun getByBusinessId(businessId: BusinessId): Flow<List<Product>> =
        productDao.getByBusinessId(businessId.value).map { list ->
            val categories = categoryDao.getByBusinessId(businessId.value).first().associateBy { it.id }
            list.map { productEntity ->
                val category = productEntity.categoryId?.let { categories[it]?.toDomain() }
                productEntity.toDomain(category)
            }
        }

    override fun getById(id: ProductId): Flow<Product?> =
        productDao.getById(id.value).map { entity ->
            entity?.let {
                val category = it.categoryId?.let { categoryId ->
                    categoryDao.getById(categoryId).first()?.toDomain()
                }
                it.toDomain(category)
            }
        }

    override suspend fun getByBarcode(businessId: BusinessId, barcode: String): Product? =
        productDao.getByBarcode(businessId.value, barcode)?.let { entity ->
            val category = entity.categoryId?.let { categoryId ->
                categoryDao.getById(categoryId).first()?.toDomain()
            }
            entity.toDomain(category)
        }

    override fun search(businessId: BusinessId, query: String): Flow<List<Product>> =
        productDao.search(businessId.value, query).map { list ->
            val categories = categoryDao.getByBusinessId(businessId.value).first().associateBy { it.id }
            list.map { productEntity ->
                val category = productEntity.categoryId?.let { categories[it]?.toDomain() }
                productEntity.toDomain(category)
            }
        }

    override fun getLowStock(businessId: BusinessId): Flow<List<Product>> =
        productDao.getLowStock(businessId.value).map { list ->
            val categories = categoryDao.getByBusinessId(businessId.value).first().associateBy { it.id }
            list.map { productEntity ->
                val category = productEntity.categoryId?.let { categories[it]?.toDomain() }
                productEntity.toDomain(category)
            }
        }

    override fun getByCategory(businessId: BusinessId, categoryId: CategoryId): Flow<List<Product>> =
        productDao.getByCategory(businessId.value, categoryId.value).map { list ->
            val categories = categoryDao.getByBusinessId(businessId.value).first().associateBy { it.id }
            list.map { productEntity ->
                val category = productEntity.categoryId?.let { categories[it]?.toDomain() }
                productEntity.toDomain(category)
            }
        }

    override fun getLowStockCount(businessId: BusinessId): Flow<Int> =
        productDao.getLowStockCount(businessId.value)

    override fun getInventoryCostValue(businessId: BusinessId): Flow<Double?> =
        productDao.getInventoryCostValue(businessId.value)

    override fun getInventorySaleValue(businessId: BusinessId): Flow<Double?> =
        productDao.getInventorySaleValue(businessId.value)

    override fun getTotalCount(businessId: BusinessId): Flow<Int> =
        productDao.getTotalCount(businessId.value)

    override suspend fun insert(product: Product) {
        ensureDefaultBusiness(product.businessId.value)
        productDao.insert(product.toEntity())
    }

    override suspend fun update(product: Product) {
        ensureDefaultBusiness(product.businessId.value)
        productDao.update(product.toEntity())
    }

    private suspend fun ensureDefaultBusiness(businessId: String) {
        val exists = businessDao.getById(businessId).first()
        if (exists == null) {
            businessDao.insert(
                BusinessEntity(
                    id = businessId,
                    name = "Mi Negocio",
                    description = null,
                    createdAt = System.currentTimeMillis(),
                    remoteId = null,
                    syncedAt = null
                )
            )
        }
    }

    override suspend fun delete(product: Product) {
        productDao.delete(product.toEntity())
    }

    override suspend fun deleteById(id: ProductId) {
        productDao.deleteById(id.value)
    }
}
