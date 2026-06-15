package com.example.inventoryappmultimod.feature.statistics.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.statistics.domain.usecase.GetStatisticsDataUseCase
import com.example.inventoryappmultimod.feature.movement.domain.model.StatisticsResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val getStatisticsDataUseCase: GetStatisticsDataUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")

    private val _uiState = MutableStateFlow<StatisticsUiState>(StatisticsUiState.Loading)
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()

    private var currentMonthsBack = 6

    init {
        loadStatistics()
    }

    fun onTimeFilterSelected(monthsBack: Int) {
        currentMonthsBack = monthsBack
        _uiState.value = StatisticsUiState.Loading
        loadStatistics()
    }

    private fun loadStatistics() {
        viewModelScope.launch {
            try {
                val result = getStatisticsDataUseCase(businessId, currentMonthsBack)
                _uiState.value = StatisticsUiState.Success(
                    statistics = result,
                    selectedFilter = currentMonthsBack
                )
            } catch (e: Exception) {
                _uiState.value = StatisticsUiState.Error(e.message ?: "Error al cargar estadísticas")
            }
        }
    }
}

sealed class StatisticsUiState {
    data object Loading : StatisticsUiState()
    data class Success(
        val statistics: StatisticsResult,
        val selectedFilter: Int
    ) : StatisticsUiState()
    data class Error(val message: String) : StatisticsUiState()
}
