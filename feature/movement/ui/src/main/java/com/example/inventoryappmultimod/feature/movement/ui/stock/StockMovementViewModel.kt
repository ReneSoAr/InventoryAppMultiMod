package com.example.inventoryappmultimod.feature.movement.ui.stock

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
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
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StockMovementViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val recordStockMovementUseCase: RecordStockMovementUseCase,
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val getProductsUseCase: GetProductsUseCase,
    private val getProductByBarcodeUseCase: GetProductByBarcodeUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")
    private val preselectedProductId: String? = savedStateHandle.get<String>("productId")
    private val initialType: String = savedStateHandle.get<String>("movementType") ?: "IN"

    private val _uiState = MutableStateFlow<StockMovementUiState>(StockMovementUiState.Loading)
    val uiState: StateFlow<StockMovementUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<StockMovementEvent>()
    val events: SharedFlow<StockMovementEvent> = _events.asSharedFlow()

    init {
        if (preselectedProductId != null) {
            loadProduct(preselectedProductId)
        } else {
            loadProducts()
        }
    }

    private fun loadProduct(productId: String) {
        getProductByIdUseCase(ProductId(productId))
            .onEach { product ->
                product?.let {
                    _uiState.value = StockMovementUiState.Form(
                        type = if (initialType == "OUT") MovementType.OUT else MovementType.IN,
                        selectedProduct = it,
                        products = emptyList(),
                        quantity = "",
                        unitCost = "",
                        salePrice = it.salePrice.toString(),
                        note = "",
                        errors = emptyMap(),
                        previewWAC = null,
                        previewProfit = null,
                        searchQuery = "",
                        searchResults = emptyList()
                    )
                } ?: run {
                    _uiState.value = StockMovementUiState.Error("Producto no encontrado")
                }
            }
            .launchIn(viewModelScope)
    }

    private fun loadProducts() {
        getProductsUseCase(businessId)
            .onEach { products ->
                _uiState.value = StockMovementUiState.Form(
                    type = if (initialType == "OUT") MovementType.OUT else MovementType.IN,
                    selectedProduct = null,
                    products = products,
                    quantity = "",
                    unitCost = "",
                    salePrice = "",
                    note = "",
                    errors = emptyMap(),
                    previewWAC = null,
                    previewProfit = null,
                    searchQuery = "",
                    searchResults = emptyList()
                )
            }
            .launchIn(viewModelScope)
    }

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

    fun onBarcodeScanned(barcode: String) {
        viewModelScope.launch {
            val product = getProductByBarcodeUseCase(businessId, barcode)
            if (product != null) {
                updateFormState {
                    it.copy(
                        selectedProduct = product,
                        salePrice = product.salePrice.toString(),
                        errors = it.errors - "product",
                        searchQuery = "",
                        searchResults = emptyList()
                    )
                }
                _events.emit(StockMovementEvent.ShowSnackbar("Producto encontrado: ${product.name}"))
            } else {
                _events.emit(StockMovementEvent.ShowSnackbar("Producto no encontrado para el código: $barcode"))
            }
        }
    }

    fun onProductSelectedById(productId: String) {
        viewModelScope.launch {
            getProductByIdUseCase(ProductId(productId))
                .collect { product ->
                    product?.let {
                        updateFormState {
                            it.copy(
                                selectedProduct = product,
                                salePrice = product.salePrice.toString(),
                                errors = it.errors - "product",
                                searchQuery = "",
                                searchResults = emptyList()
                            )
                        }
                        _events.emit(StockMovementEvent.ShowSnackbar("Producto encontrado: ${product.name}"))
                    }
                }
        }
    }

    fun onClearProduct() {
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
            val newWAC = if (product.currentStock == 0.0) {
                entryCost
            } else {
                ((product.currentStock * product.weightedAverageCost) + (quantity * entryCost)) /
                    (product.currentStock + quantity)
            }
            _uiState.value = current.copy(previewWAC = newWAC)
        } else {
            val salePrice = current.salePrice.toDoubleOrNull() ?: return
            val profit = quantity * (salePrice - product.weightedAverageCost)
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
