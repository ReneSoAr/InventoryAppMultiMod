package com.example.inventoryappmultimod.feature.dashboard.domain.usecase

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.movement.domain.model.DashboardMetrics
import com.example.inventoryappmultimod.feature.movement.domain.usecase.GetDashboardMetricsUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetDashboardDataUseCase @Inject constructor(
    private val getDashboardMetricsUseCase: GetDashboardMetricsUseCase
) {
    operator fun invoke(businessId: BusinessId): Flow<DashboardMetrics> =
        getDashboardMetricsUseCase(businessId)
}
