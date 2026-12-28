package com.example.inventoryappmultimod.feature.movement.ui.stock

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StockCalculator
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByBarcodeUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByIdUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductsUseCase
import com.example.inventoryappmultimod.feature.movement.domain.usecase.RecordStockMovementUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StockMovementViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val recordStockMovementUseCase: RecordStockMovementUseCase,
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val getProductsUseCase: GetProductsUseCase,
    private val getProductByBarcodeUseCase: GetProductByBarcodeUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")
    private val scannedProductIdFlow = savedStateHandle.getStateFlow<String?>("scannedProductId", null)
    private val scannedBarcodeFlow = savedStateHandle.getStateFlow<String?>("scannedBarcode", null)
    private val initialType: MovementType =
        if (savedStateHandle.get<String>("movementType") == "OUT") MovementType.OUT else MovementType.IN

    private val _uiState = MutableStateFlow<StockMovementUiState>(StockMovementUiState.Loading)
    val uiState: StateFlow<StockMovementUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<StockMovementEvent>()
    val events: SharedFlow<StockMovementEvent> = _events.asSharedFlow()

    init {
        observeScanResults()
        if (savedStateHandle.get<String>("scannedBarcode") == null &&
            savedStateHandle.get<String>("scannedProductId") == null
        ) {
            loadProducts()
        }
    }

    private fun observeScanResults() {
        viewModelScope.launch {
            combine(scannedBarcodeFlow, scannedProductIdFlow) { barcode, productId ->
                barcode to productId
            }
                .distinctUntilChanged()
                .collect { (barcode, productId) ->
                    when {
                        barcode != null -> loadProductByBarcode(barcode)
                        productId != null -> loadProduct(productId)
                    }
                }
        }
    }

    private fun loadProduct(productId: String) {
        viewModelScope.launch {
            val product = getProductByIdUseCase(ProductId(productId)).first()
            _uiState.value = if (product != null) {
                createFormState(selectedProduct = product, products = emptyList())
            } else {
                StockMovementUiState.Error("Producto no encontrado")
            }
        }
    }

    private fun loadProductByBarcode(barcode: String) {
        viewModelScope.launch {
            val product = getProductByBarcodeUseCase(businessId, barcode)
            if (product != null) {
                _uiState.value = createFormState(selectedProduct = product, products = emptyList())
            } else {
                _events.emit(StockMovementEvent.ShowSnackbar("Producto no encontrado para el código: $barcode"))
                loadProducts()
            }
        }
    }

    private fun loadProducts() {
        viewModelScope.launch {
            val products = getProductsUseCase(businessId).first()
            _uiState.value = createFormState(selectedProduct = null, products = products)
        }
    }

    private fun createFormState(
        selectedProduct: Product?,
        products: List<Product>
    ): StockMovementUiState.Form = StockMovementUiState.Form(
        type = initialType,
        selectedProduct = selectedProduct,
        products = products,
        quantity = "",
        unitCost = "",
        salePrice = selectedProduct?.salePrice?.toString() ?: "",
        note = "",
        errors = emptyMap(),
        previewWAC = null,
        previewProfit = null,
        searchQuery = "",
        searchResults = emptyList()
    )

    fun onTypeChange(type: MovementType) {
        updateFormState { it.copy(type = type, errors = emptyMap()) }
    }

    fun onProductSelected(product: Product) {
        updateFormState {
            it.copy(
                selectedProduct = product,
                salePrice = product.salePrice.toString(),
                errors = it.errors - "product",
                searchQuery = "",
                searchResults = emptyList()
            )
        }
    }

    fun onSearchQueryChange(query: String) {
        updateFormState {
            it.copy(searchQuery = query)
        }
        if (query.isBlank()) {
            updateFormState { it.copy(searchResults = emptyList()) }
            return
        }
        val current = _uiState.value as? StockMovementUiState.Form ?: return
        val filtered = current.products.filter { product ->
            product.name.contains(query, ignoreCase = true) ||
            product.barcode?.contains(query, ignoreCase = true) == true
        }
        updateFormState { it.copy(searchResults = filtered) }
    }

    fun onClearProduct() {
        savedStateHandle["scannedProductId"] = null
        savedStateHandle["scannedBarcode"] = null
        updateFormState {
            it.copy(
                selectedProduct = null,
                searchQuery = "",
                searchResults = emptyList(),
                salePrice = "",
                errors = emptyMap()
            )
        }
    }

    fun onQuantityChange(value: String) {
        updateFormState {
            it.copy(quantity = value, errors = it.errors - "quantity", previewWAC = null, previewProfit = null)
        }
        updatePreview()
    }

    fun onUnitCostChange(value: String) {
        updateFormState {
            it.copy(unitCost = value, errors = it.errors - "unitCost", previewWAC = null)
        }
        updatePreview()
    }

    fun onSalePriceChange(value: String) {
        updateFormState {
            it.copy(salePrice = value, errors = it.errors - "salePrice", previewProfit = null)
        }
        updatePreview()
    }

    fun onNoteChange(value: String) {
        updateFormState { it.copy(note = value) }
    }

    private fun updatePreview() {
        val current = _uiState.value as? StockMovementUiState.Form ?: return
        val product = current.selectedProduct ?: return
        val quantity = current.quantity.toDoubleOrNull() ?: return

        if (current.type == MovementType.IN) {
            val entryCost = current.unitCost.toDoubleOrNull() ?: return
            val newWAC = StockCalculator.calculateNewWeightedAverageCost(
                currentStock = product.currentStock,
                currentWeightedAverageCost = product.weightedAverageCost,
                quantity = quantity,
                entryCost = entryCost
            )
            _uiState.value = current.copy(previewWAC = newWAC)
        } else {
            val salePrice = current.salePrice.toDoubleOrNull() ?: return
            val profit = StockCalculator.calculateProfit(
                quantity = quantity,
                salePrice = salePrice,
                weightedAverageCost = product.weightedAverageCost
            )
            _uiState.value = current.copy(previewProfit = profit)
        }
    }

    fun onSave() {
        val current = _uiState.value as? StockMovementUiState.Form ?: return
        val errors = validateForm(current)
        if (errors.isNotEmpty()) {
            _uiState.value = current.copy(errors = errors)
            return
        }

        val product = current.selectedProduct ?: return
        val quantity = current.quantity.toDouble()

        viewModelScope.launch {
            try {
                val result = when (current.type) {
                    MovementType.IN -> {
                        val entryCost = current.unitCost.toDouble()
                        recordStockMovementUseCase(
                            businessId = businessId,
                            productId = product.id,
                            type = MovementType.IN,
                            quantity = quantity,
                            entryCost = entryCost,
                            note = current.note.takeIf { it.isNotBlank() }
                        )
                    }
                    MovementType.OUT -> {
                        val salePrice = current.salePrice.toDouble()
                        recordStockMovementUseCase(
                            businessId = businessId,
                            productId = product.id,
                            type = MovementType.OUT,
                            quantity = quantity,
                            salePrice = salePrice,
                            note = current.note.takeIf { it.isNotBlank() }
                        )
                    }
                }

                result.onSuccess {
                    _events.emit(StockMovementEvent.NavigateBack)
                }.onFailure { error ->
                    _events.emit(StockMovementEvent.ShowSnackbar(error.message ?: "Error desconocido"))
                }
            } catch (e: Exception) {
                _events.emit(StockMovementEvent.ShowSnackbar("Error al guardar: ${e.message ?: "Error desconocido"}"))
            }
        }
    }

    private fun validateForm(state: StockMovementUiState.Form): Map<String, String> {
        val errors = mutableMapOf<String, String>()
        if (state.selectedProduct == null) {
            errors["product"] = "Selecciona un producto"
        }
        val quantity = state.quantity.toDoubleOrNull()
        if (quantity == null || quantity <= 0) {
            errors["quantity"] = "La cantidad debe ser mayor a 0"
        }
        if (state.type == MovementType.IN) {
            val cost = state.unitCost.toDoubleOrNull()
            if (cost == null || cost < 0) {
                errors["unitCost"] = "El costo debe ser mayor o igual a 0"
            }
        }
        if (state.type == MovementType.OUT) {
            val price = state.salePrice.toDoubleOrNull()
            if (price == null || price <= 0) {
                errors["salePrice"] = "El precio debe ser mayor a 0"
            }
            if (quantity != null && state.selectedProduct != null && quantity > state.selectedProduct.currentStock) {
                errors["quantity"] = "Stock insuficiente. Disponible: ${state.selectedProduct.currentStock}"
            }
        }
        return errors
    }

    private fun updateFormState(update: (StockMovementUiState.Form) -> StockMovementUiState.Form) {
        val current = _uiState.value
        if (current is StockMovementUiState.Form) {
            _uiState.value = update(current)
        }
    }
}

sealed class StockMovementUiState {
    data object Loading : StockMovementUiState()
    data class Form(
        val type: MovementType,
        val selectedProduct: Product?,
        val products: List<Product>,
        val quantity: String,
        val unitCost: String,
        val salePrice: String,
        val note: String,
        val errors: Map<String, String>,
        val previewWAC: Double?,
        val previewProfit: Double?,
        val searchQuery: String = "",
        val searchResults: List<Product> = emptyList()
    ) : StockMovementUiState()
    data class Error(val message: String) : StockMovementUiState()
}

sealed class StockMovementEvent {
    data object NavigateBack : StockMovementEvent()
    data class ShowSnackbar(val message: String) : StockMovementEvent()
}
