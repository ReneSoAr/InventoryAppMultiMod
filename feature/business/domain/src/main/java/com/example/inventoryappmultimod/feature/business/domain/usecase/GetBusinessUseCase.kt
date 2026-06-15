package com.example.inventoryappmultimod.feature.business.domain.usecase

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.business.domain.model.Business
import com.example.inventoryappmultimod.feature.business.domain.repository.BusinessRepository
import javax.inject.Inject

class GetBusinessByIdUseCase @Inject constructor(
    private val repository: BusinessRepository
) {
    operator fun invoke(id: BusinessId) = repository.getById(id)
}

class GetDefaultBusinessUseCase @Inject constructor(
    private val repository: BusinessRepository
) {
    operator fun invoke() = repository.getById(BusinessId(DEFAULT_BUSINESS_ID))

    companion object {
        const val DEFAULT_BUSINESS_ID = "business-default"
    }
}
