package com.example.inventoryappmultimod.feature.product.ui.form

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.category.domain.model.Category
import com.example.inventoryappmultimod.feature.category.domain.usecase.GetCategoriesUseCase
import com.example.inventoryappmultimod.feature.category.domain.usecase.SaveCategoryUseCase
import com.example.inventoryappmultimod.feature.product.domain.model.SaveProductRequest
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
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ProductFormViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val saveProductUseCase: SaveProductUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val saveCategoryUseCase: SaveCategoryUseCase
) : ViewModel() {

    private val existingProductId: String? = savedStateHandle.get<String>("productId")
    private val businessId = BusinessId("business-default")

    private val _uiState = MutableStateFlow<ProductFormUiState>(ProductFormUiState.Loading)
    val uiState: StateFlow<ProductFormUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<ProductFormEvent>()
    val events: SharedFlow<ProductFormEvent> = _events.asSharedFlow()

    init {
        loadCategories()
        existingProductId?.let { loadProduct(it) } ?: run {
            _uiState.value = ProductFormUiState.Form(
                name = "",
                description = "",
                barcode = "",
                salePrice = "",
                minStockAlert = "0",
                selectedCategory = null,
                categories = emptyList(),
                errors = emptyMap(),
                isEditMode = false,
                photoUri = null,
                photoCropX = null,
                photoCropY = null,
                photoCropScale = null
            )
        }
    }

    private fun loadCategories() {
        getCategoriesUseCase(businessId)
            .onEach { categories ->
                updateFormState { it.copy(categories = categories) }
            }
            .launchIn(viewModelScope)
    }

    private fun loadProduct(productId: String) {
        getProductByIdUseCase(ProductId(productId))
            .onEach { product ->
                product?.let {
                    _uiState.value = ProductFormUiState.Form(
                        name = it.name,
                        description = it.description ?: "",
                        barcode = it.barcode ?: "",
                        salePrice = it.salePrice.toString(),
                        minStockAlert = it.minStockAlert.toString(),
                        selectedCategory = it.category,
                        categories = emptyList(),
                        errors = emptyMap(),
                        isEditMode = true,
                        photoUri = it.photoUri,
                        photoCropX = it.photoCropX,
                        photoCropY = it.photoCropY,
                        photoCropScale = it.photoCropScale
                    )
                } ?: run {
                    _uiState.value = ProductFormUiState.Error("Producto no encontrado")
                }
            }
            .launchIn(viewModelScope)
    }

    fun onNameChange(value: String) {
        updateFormState { it.copy(name = value, errors = it.errors - "name") }
    }

    fun onDescriptionChange(value: String) {
        updateFormState { it.copy(description = value) }
    }

    fun onBarcodeChange(value: String) {
        updateFormState { it.copy(barcode = value) }
    }

    fun onBarcodeScanned(barcode: String) {
        updateFormState { it.copy(barcode = barcode) }
    }

    fun onSalePriceChange(value: String) {
        updateFormState { it.copy(salePrice = value, errors = it.errors - "salePrice") }
    }

    fun onMinStockAlertChange(value: String) {
        updateFormState { it.copy(minStockAlert = value) }
    }

    fun onCategorySelected(category: Category?) {
        updateFormState { it.copy(selectedCategory = category) }
    }

    fun onPhotoUriChange(uri: String?) {
        updateFormState { it.copy(photoUri = uri, photoCropX = null, photoCropY = null, photoCropScale = null) }
    }

    fun onCreateCategory(name: String) {
        viewModelScope.launch {
            try {
                val newCategory = Category(
                    id = CategoryId(UUID.randomUUID().toString()),
                    businessId = businessId,
                    name = name.trim()
                )
                saveCategoryUseCase(newCategory)
                updateFormState { it.copy(selectedCategory = newCategory) }
                _events.emit(ProductFormEvent.ShowSnackbar("Categoría creada"))
            } catch (e: Exception) {
                _events.emit(ProductFormEvent.ShowSnackbar("Error: ${e.message}"))
            }
        }
    }

    fun onSave() {
        val currentState = _uiState.value as? ProductFormUiState.Form ?: return
        val errors = validateForm(currentState)
        if (errors.isNotEmpty()) {
            _uiState.value = currentState.copy(errors = errors)
            return
        }

        viewModelScope.launch {
            try {
                val request = SaveProductRequest(
                    id = existingProductId?.let { ProductId(it) },
                    businessId = businessId,
                    name = currentState.name.trim(),
                    description = currentState.description.takeIf { it.isNotBlank() },
                    barcode = currentState.barcode.takeIf { it.isNotBlank() },
                    category = currentState.selectedCategory,
                    salePrice = currentState.salePrice.toDouble(),
                    minStockAlert = currentState.minStockAlert.toDoubleOrNull() ?: 0.0,
                    photoUri = currentState.photoUri,
                    photoCropX = currentState.photoCropX,
                    photoCropY = currentState.photoCropY,
                    photoCropScale = currentState.photoCropScale
                )
                saveProductUseCase(request)
                _events.emit(ProductFormEvent.NavigateBack)
            } catch (e: Exception) {
                _events.emit(ProductFormEvent.ShowSnackbar("Error al guardar: ${e.message}"))
            }
        }
    }

    private fun validateForm(state: ProductFormUiState.Form): Map<String, String> {
        val errors = mutableMapOf<String, String>()
        if (state.name.isBlank()) {
            errors["name"] = "El nombre es obligatorio"
        }
        val price = state.salePrice.toDoubleOrNull()
        if (price == null || price <= 0) {
            errors["salePrice"] = "El precio debe ser mayor a 0"
        }
        return errors
    }

    private fun updateFormState(update: (ProductFormUiState.Form) -> ProductFormUiState.Form) {
        val current = _uiState.value
        if (current is ProductFormUiState.Form) {
            _uiState.value = update(current)
        }
    }
}

sealed class ProductFormUiState {
    data object Loading : ProductFormUiState()
    data class Form(
        val name: String,
        val description: String,
        val barcode: String,
        val salePrice: String,
        val minStockAlert: String,
        val selectedCategory: Category?,
        val categories: List<Category>,
        val errors: Map<String, String>,
        val isEditMode: Boolean,
        val photoUri: String?,
        val photoCropX: Float? = null,
        val photoCropY: Float? = null,
        val photoCropScale: Float? = null
    ) : ProductFormUiState()
    data class Error(val message: String) : ProductFormUiState()
}

sealed class ProductFormEvent {
    data object NavigateBack : ProductFormEvent()
    data class ShowSnackbar(val message: String) : ProductFormEvent()
}
