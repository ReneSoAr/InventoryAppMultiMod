package com.example.inventoryappmultimod.feature.statistics.domain.usecase

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.movement.domain.model.StatisticsResult
import com.example.inventoryappmultimod.feature.movement.domain.usecase.GetStatisticsUseCase
import javax.inject.Inject

class GetStatisticsDataUseCase @Inject constructor(
    private val getStatisticsUseCase: GetStatisticsUseCase
) {
    suspend operator fun invoke(businessId: BusinessId, monthsBack: Int): StatisticsResult =
        getStatisticsUseCase(businessId, monthsBack)
}
