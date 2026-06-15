package com.example.inventoryappmultimod.feature.category.data.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao
import com.example.inventoryappmultimod.feature.category.data.mapper.toDomain
import com.example.inventoryappmultimod.feature.category.data.mapper.toEntity
import com.example.inventoryappmultimod.feature.category.domain.model.Category
import com.example.inventoryappmultimod.feature.category.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getByBusinessId(businessId: BusinessId): Flow<List<Category>> =
        categoryDao.getByBusinessId(businessId.value).map { list -> list.map { it.toDomain() } }

    override fun getById(id: CategoryId): Flow<Category?> =
        categoryDao.getById(id.value).map { it?.toDomain() }

    override suspend fun insert(category: Category) {
        categoryDao.insert(category.toEntity())
    }

    override suspend fun update(category: Category) {
        categoryDao.update(category.toEntity())
    }

    override suspend fun delete(category: Category) {
        categoryDao.delete(category.toEntity())
    }

    override suspend fun deleteById(id: CategoryId) {
        categoryDao.deleteById(id.value)
    }
}
