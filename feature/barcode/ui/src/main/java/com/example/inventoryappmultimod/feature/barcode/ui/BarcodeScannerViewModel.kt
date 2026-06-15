package com.example.inventoryappmultimod.feature.barcode.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.feature.barcode.domain.model.BarcodeScannerMode
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByBarcodeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BarcodeScannerViewModel @Inject constructor(
    private val getProductByBarcodeUseCase: GetProductByBarcodeUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")

    private val _uiState = MutableStateFlow<BarcodeScannerUiState>(BarcodeScannerUiState.Scanning)
    val uiState: StateFlow<BarcodeScannerUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<BarcodeScannerEvent>()
    val events: SharedFlow<BarcodeScannerEvent> = _events.asSharedFlow()

    private var lastScannedBarcode: String? = null
    private var lastScanTime: Long = 0

    fun onBarcodeDetected(barcode: String, mode: BarcodeScannerMode) {
        val currentTime = System.currentTimeMillis()
        if (barcode == lastScannedBarcode && (currentTime - lastScanTime) < 1500) {
            return
        }

        lastScannedBarcode = barcode
        lastScanTime = currentTime

        viewModelScope.launch {
            _events.emit(BarcodeScannerEvent.Vibrate)
        }

        _uiState.value = BarcodeScannerUiState.Detected(barcode)

        viewModelScope.launch {
            when (mode) {
                BarcodeScannerMode.Search -> handleSearchMode(barcode)
                BarcodeScannerMode.Assign -> handleAssignMode(barcode)
            }
        }
    }

    private suspend fun handleSearchMode(barcode: String) {
        val product = getProductByBarcodeUseCase(businessId, barcode)
        if (product != null) {
            _events.emit(BarcodeScannerEvent.NavigateToProductDetail(product.id.value))
        } else {
            _events.emit(BarcodeScannerEvent.ShowCreateProductDialog(barcode))
        }
    }

    private suspend fun handleAssignMode(barcode: String) {
        val existingProduct = getProductByBarcodeUseCase(businessId, barcode)
        if (existingProduct != null) {
            _events.emit(
                BarcodeScannerEvent.ShowError(
                    "Este código ya está asignado a ${existingProduct.name}"
                )
            )
            _uiState.value = BarcodeScannerUiState.Scanning
        } else {
            _events.emit(BarcodeScannerEvent.ReturnBarcode(barcode))
        }
    }

    fun onManualEntry(barcode: String, mode: BarcodeScannerMode) {
        viewModelScope.launch {
            _uiState.value = BarcodeScannerUiState.Detected(barcode)
            when (mode) {
                BarcodeScannerMode.Search -> handleSearchMode(barcode)
                BarcodeScannerMode.Assign -> handleAssignMode(barcode)
            }
        }
    }

    fun onDismissDialog() {
        _uiState.value = BarcodeScannerUiState.Scanning
    }
}

sealed class BarcodeScannerUiState {
    data object Scanning : BarcodeScannerUiState()
    data class Detected(val barcode: String) : BarcodeScannerUiState()
}

sealed class BarcodeScannerEvent {
    data object Vibrate : BarcodeScannerEvent()
    data class NavigateToProductDetail(val productId: String) : BarcodeScannerEvent()
    data class ShowCreateProductDialog(val barcode: String) : BarcodeScannerEvent()
    data class ReturnBarcode(val barcode: String) : BarcodeScannerEvent()
    data class ShowError(val message: String) : BarcodeScannerEvent()
}
