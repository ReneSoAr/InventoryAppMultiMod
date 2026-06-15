package com.example.inventoryappmultimod.feature.business.data.repository

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao
import com.example.inventoryappmultimod.feature.business.data.mapper.toDomain
import com.example.inventoryappmultimod.feature.business.data.mapper.toEntity
import com.example.inventoryappmultimod.feature.business.domain.model.Business
import com.example.inventoryappmultimod.feature.business.domain.repository.BusinessRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class BusinessRepositoryImpl @Inject constructor(
    private val businessDao: BusinessDao
) : BusinessRepository {

    override fun getAll(): Flow<List<Business>> =
        businessDao.getAll().map { list -> list.map { it.toDomain() } }

    override fun getById(id: BusinessId): Flow<Business?> =
        businessDao.getById(id.value).map { it?.toDomain() }

    override suspend fun insert(business: Business) {
        businessDao.insert(business.toEntity())
    }

    override suspend fun update(business: Business) {
        businessDao.update(business.toEntity())
    }

    override suspend fun delete(business: Business) {
        businessDao.delete(business.toEntity())
    }
}
