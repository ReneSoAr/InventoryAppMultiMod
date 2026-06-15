package com.example.inventoryappmultimod.feature.reports.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import android.content.Context
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.reports.domain.usecase.ExportInventoryToPdfUseCase
import com.example.inventoryappmultimod.feature.reports.domain.usecase.ExportMovementsToExcelUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val exportInventoryToPdfUseCase: ExportInventoryToPdfUseCase,
    private val exportMovementsToExcelUseCase: ExportMovementsToExcelUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")

    private val _uiState = MutableStateFlow(ReportsUiState())
    val uiState: StateFlow<ReportsUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<ReportsEvent>()
    val events: SharedFlow<ReportsEvent> = _events.asSharedFlow()

    fun onExportInventoryPdf() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = exportInventoryToPdfUseCase(
                businessId = businessId,
                businessName = "Mi Negocio",
                outputDir = context.cacheDir
            )
            _uiState.update { it.copy(isLoading = false) }
            result.fold(
                onSuccess = { file -> _events.emit(ReportsEvent.ShareFile(file, "application/pdf")) },
                onFailure = { e -> _uiState.update { it.copy(error = e.message) } }
            )
        }
    }

    fun onExportMovementsExcel() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val (start, end) = calculateDateRange(uiState.value.selectedPeriodDays)
            val result = exportMovementsToExcelUseCase(
                businessId = businessId,
                businessName = "Mi Negocio",
                startDate = start,
                endDate = end,
                outputDir = context.cacheDir
            )
            _uiState.update { it.copy(isLoading = false) }
            result.fold(
                onSuccess = { file -> _events.emit(ReportsEvent.ShareFile(file, "application/vnd.ms-excel")) },
                onFailure = { e -> _uiState.update { it.copy(error = e.message) } }
            )
        }
    }

    fun onPeriodSelected(days: Int) {
        _uiState.update { it.copy(selectedPeriodDays = days) }
    }

    fun onErrorShown() {
        _uiState.update { it.copy(error = null) }
    }

    private fun calculateDateRange(days: Int): Pair<Long, Long> {
        val calendar = Calendar.getInstance()
        val end = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, -days)
        val start = calendar.timeInMillis
        return start to end
    }
}

data class ReportsUiState(
    val isLoading: Boolean = false,
    val selectedPeriodDays: Int = 30,
    val error: String? = null
)

sealed class ReportsEvent {
    data class ShareFile(val file: File, val mimeType: String) : ReportsEvent()
}
