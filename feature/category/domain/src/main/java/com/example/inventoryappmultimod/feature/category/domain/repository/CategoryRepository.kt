package com.example.inventoryappmultimod.feature.category.domain.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.feature.category.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun getByBusinessId(businessId: BusinessId): Flow<List<Category>>
    fun getById(id: CategoryId): Flow<Category?>
    suspend fun insert(category: Category)
    suspend fun update(category: Category)
    suspend fun delete(category: Category)
    suspend fun deleteById(id: CategoryId)
}
