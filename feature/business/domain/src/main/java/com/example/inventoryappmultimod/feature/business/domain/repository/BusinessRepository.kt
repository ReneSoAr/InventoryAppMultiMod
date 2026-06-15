package com.example.inventoryappmultimod.feature.business.domain.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.business.domain.model.Business
import kotlinx.coroutines.flow.Flow

interface BusinessRepository {
    fun getAll(): Flow<List<Business>>
    fun getById(id: BusinessId): Flow<Business?>
    suspend fun insert(business: Business)
    suspend fun update(business: Business)
    suspend fun delete(business: Business)
}
