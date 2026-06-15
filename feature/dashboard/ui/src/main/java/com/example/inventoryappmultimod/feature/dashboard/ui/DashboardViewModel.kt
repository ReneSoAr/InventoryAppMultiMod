package com.example.inventoryappmultimod.feature.dashboard.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.dashboard.domain.usecase.GetDashboardDataUseCase
import com.example.inventoryappmultimod.feature.movement.domain.model.DashboardMetrics
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetLowStockProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getDashboardDataUseCase: GetDashboardDataUseCase,
    private val getLowStockProductsUseCase: GetLowStockProductsUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")

    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    private fun loadDashboard() {
        getDashboardDataUseCase(businessId)
            .onEach { metrics ->
                _uiState.value = DashboardUiState.Success(metrics)
            }
            .launchIn(viewModelScope)
    }

    fun onRefresh() {
        _uiState.value = DashboardUiState.Loading
        loadDashboard()
    }

    fun getLowStockProducts(): Flow<List<Product>> =
        getLowStockProductsUseCase(businessId)
}

sealed class DashboardUiState {
    data object Loading : DashboardUiState()
    data class Success(val metrics: DashboardMetrics) : DashboardUiState()
    data class Error(val message: String) : DashboardUiState()
}
