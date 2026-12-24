package com.example.inventoryappmultimod.feature.movement.ui.history

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.movement.domain.usecase.GetStockMovementsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class MovementHistoryViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getStockMovementsUseCase: GetStockMovementsUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")

    private val _uiState = MutableStateFlow<MovementHistoryUiState>(MovementHistoryUiState.Loading)
    val uiState: StateFlow<MovementHistoryUiState> = _uiState.asStateFlow()

    private var currentProductId: ProductId? =
        savedStateHandle.get<String>("productId")?.let(::ProductId)
    private var currentStartDate: Long = getStartOfMonth()
    private var currentEndDate: Long = System.currentTimeMillis()

    init {
        loadMovements()
    }

    private fun loadMovements() {
        getStockMovementsUseCase(
            businessId = businessId,
            productId = currentProductId,
            startDate = currentStartDate,
            endDate = currentEndDate
        )
            .onEach { movements ->
                val totalProfit = movements.filter { it.type == MovementType.OUT }
                    .sumOf { it.totalProfit }
                val totalQuantity = movements.sumOf { it.quantity }
                _uiState.value = MovementHistoryUiState.Success(
                    movements = movements,
                    totalProfit = totalProfit,
                    totalQuantity = totalQuantity,
                    startDate = currentStartDate,
                    endDate = currentEndDate
                )
            }
            .launchIn(viewModelScope)
    }

    fun onDateRangeChanged(startDate: Long, endDate: Long) {
        currentStartDate = startDate
        currentEndDate = endDate
        loadMovements()
    }

    fun onProductFilterChanged(productId: ProductId?) {
        currentProductId = productId
        loadMovements()
    }

    fun onFilterToday() {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        onDateRangeChanged(calendar.timeInMillis, System.currentTimeMillis())
    }

    fun onFilterWeek() {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_WEEK, -7)
        onDateRangeChanged(calendar.timeInMillis, System.currentTimeMillis())
    }

    fun onFilterMonth() {
        onDateRangeChanged(getStartOfMonth(), System.currentTimeMillis())
    }

    private fun getStartOfMonth(): Long {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }
}

sealed class MovementHistoryUiState {
    data object Loading : MovementHistoryUiState()
    data class Success(
        val movements: List<StockMovement>,
        val totalProfit: Double,
        val totalQuantity: Double,
        val startDate: Long,
        val endDate: Long
    ) : MovementHistoryUiState()
    data class Error(val message: String) : MovementHistoryUiState()
}
