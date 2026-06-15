package com.example.inventoryappmultimod.feature.product.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.model.SaveProductRequest
import com.example.inventoryappmultimod.feature.product.domain.usecase.DeleteProductUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByIdUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.SaveProductUseCase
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
class ProductDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val deleteProductUseCase: DeleteProductUseCase,
    private val saveProductUseCase: SaveProductUseCase
) : ViewModel() {

    private val productId = ProductId(savedStateHandle.get<String>("productId") ?: "")

    private val _uiState = MutableStateFlow<ProductDetailUiState>(ProductDetailUiState.Loading)
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<ProductDetailEvent>()
    val events: SharedFlow<ProductDetailEvent> = _events.asSharedFlow()

    init {
        loadProduct()
    }

    private fun loadProduct() {
        getProductByIdUseCase(productId)
            .onEach { product ->
                if (product != null) {
                    _uiState.value = ProductDetailUiState.Success(product)
                } else {
                    _uiState.value = ProductDetailUiState.Error("Producto no encontrado")
                }
            }
            .launchIn(viewModelScope)
    }

    fun onDeleteProduct() {
        viewModelScope.launch {
            try {
                deleteProductUseCase(productId)
                _events.emit(ProductDetailEvent.NavigateBack)
            } catch (e: Exception) {
                _events.emit(ProductDetailEvent.ShowSnackbar("Error al eliminar: ${e.message}"))
            }
        }
    }

    fun onNavigateToEdit() {
        viewModelScope.launch {
            _events.emit(ProductDetailEvent.NavigateToEdit(productId.value))
        }
    }

    fun onNavigateToStockEntry() {
        viewModelScope.launch {
            _events.emit(ProductDetailEvent.NavigateToStockMovement(productId.value, "IN"))
        }
    }

    fun onNavigateToStockSale() {
        viewModelScope.launch {
            _events.emit(ProductDetailEvent.NavigateToStockMovement(productId.value, "OUT"))
        }
    }

    fun onNavigateToHistory() {
        viewModelScope.launch {
            _events.emit(ProductDetailEvent.NavigateToMovementHistory(productId.value))
        }
    }

    fun onImageSelected(newPhotoUri: String) {
        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is ProductDetailUiState.Success) {
                try {
                    val p = currentState.product
                    val request = SaveProductRequest(
                        id = p.id,
                        businessId = p.businessId,
                        name = p.name,
                        description = p.description,
                        barcode = p.barcode,
                        category = p.category,
                        salePrice = p.salePrice,
                        minStockAlert = p.minStockAlert,
                        photoUri = newPhotoUri,
                        photoCropX = null,
                        photoCropY = null,
                        photoCropScale = null
                    )
                    saveProductUseCase(request)
                    _events.emit(ProductDetailEvent.ShowSnackbar("Imagen actualizada correctamente"))
                } catch (e: Exception) {
                    _events.emit(ProductDetailEvent.ShowSnackbar("Error al actualizar imagen: ${e.message}"))
                }
            }
        }
    }

    fun onCropSaved(cropX: Float, cropY: Float, cropScale: Float) {
        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is ProductDetailUiState.Success) {
                try {
                    val p = currentState.product
                    val request = SaveProductRequest(
                        id = p.id,
                        businessId = p.businessId,
                        name = p.name,
                        description = p.description,
                        barcode = p.barcode,
                        category = p.category,
                        salePrice = p.salePrice,
                        minStockAlert = p.minStockAlert,
                        photoUri = p.photoUri,
                        photoCropX = cropX,
                        photoCropY = cropY,
                        photoCropScale = cropScale
                    )
                    saveProductUseCase(request)
                    _events.emit(ProductDetailEvent.ShowSnackbar("Recorte guardado correctamente"))
                } catch (e: Exception) {
                    _events.emit(ProductDetailEvent.ShowSnackbar("Error al guardar recorte: ${e.message}"))
                }
            }
        }
    }
}

sealed class ProductDetailUiState {
    data object Loading : ProductDetailUiState()
    data class Success(val product: Product) : ProductDetailUiState()
    data class Error(val message: String) : ProductDetailUiState()
}

sealed class ProductDetailEvent {
    data object NavigateBack : ProductDetailEvent()
    data class ShowSnackbar(val message: String) : ProductDetailEvent()
    data class NavigateToEdit(val productId: String) : ProductDetailEvent()
    data class NavigateToStockMovement(val productId: String, val type: String) : ProductDetailEvent()
    data class NavigateToMovementHistory(val productId: String) : ProductDetailEvent()
}
