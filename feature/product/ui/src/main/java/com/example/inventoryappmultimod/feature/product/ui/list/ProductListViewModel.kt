package com.example.inventoryappmultimod.feature.product.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.category.domain.model.Category
import com.example.inventoryappmultimod.feature.category.domain.usecase.GetCategoriesUseCase
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.usecase.DeleteProductUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductsUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.SearchProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class ProductListViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val searchProductsUseCase: SearchProductsUseCase,
    private val deleteProductUseCase: DeleteProductUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val businessId = BusinessId("business-default")

    private val _uiState = MutableStateFlow<ProductListUiState>(ProductListUiState.Loading)
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<ProductListEvent>()
    val events: SharedFlow<ProductListEvent> = _events.asSharedFlow()

    private val searchQuery = MutableStateFlow("")
    private val selectedCategory = MutableStateFlow<CategoryId?>(null)
    private val lowStockFilter = MutableStateFlow(false)

    init {
        loadProducts()
        observeSearch()
    }

    private fun loadProducts() {
        combine(
            getProductsUseCase(businessId),
            getCategoriesUseCase(businessId),
            searchQuery,
            selectedCategory,
            lowStockFilter
        ) { products, categories, query, categoryId, lowStock ->
            val filtered = filterProducts(products, query, categoryId, lowStock)
            if (filtered.isEmpty() && query.isBlank() && categoryId == null && !lowStock) {
                ProductListUiState.Empty(categories)
            } else {
                ProductListUiState.Success(
                    products = filtered,
                    categories = categories,
                    selectedCategoryId = categoryId,
                    searchQuery = query,
                    lowStockFilter = lowStock
                )
            }
        }.onEach { state ->
            _uiState.value = state
        }.launchIn(viewModelScope)
    }

    private fun observeSearch() {
        searchQuery
            .debounce(300)
            .distinctUntilChanged()
            .onEach { query ->
                if (query.isNotBlank()) {
                    searchProductsUseCase(businessId, query)
                        .onEach { products ->
                            val currentState = _uiState.value
                            val categories = if (currentState is ProductListUiState.Success) {
                                currentState.categories
                            } else emptyList()
                            _uiState.value = ProductListUiState.Success(
                                products = products,
                                categories = categories,
                                selectedCategoryId = selectedCategory.value,
                                searchQuery = query
                            )
                        }.launchIn(viewModelScope)
                }
            }.launchIn(viewModelScope)
    }

    private fun filterProducts(
        products: List<Product>,
        query: String,
        categoryId: CategoryId?,
        lowStock: Boolean
    ): List<Product> {
        return products.filter { product ->
            val matchesCategory = categoryId == null || product.category?.id == categoryId
            val matchesQuery = query.isBlank() ||
                product.name.contains(query, ignoreCase = true) ||
                product.barcode?.contains(query, ignoreCase = true) == true
            val matchesLowStock = !lowStock || product.currentStock <= product.minStockAlert
            matchesCategory && matchesQuery && matchesLowStock
        }
    }

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
    }

    fun onCategorySelected(categoryId: CategoryId?) {
        selectedCategory.value = categoryId
    }

    fun onLowStockFilterToggle() {
        lowStockFilter.value = !lowStockFilter.value
    }

    fun onDeleteProduct(productId: ProductId) {
        viewModelScope.launch {
            try {
                deleteProductUseCase(productId)
                _events.emit(ProductListEvent.ShowSnackbar("Producto eliminado"))
            } catch (e: Exception) {
                _events.emit(ProductListEvent.ShowSnackbar("Error al eliminar: ${e.message}"))
            }
        }
    }

    fun onNavigateToDetail(productId: ProductId) {
        viewModelScope.launch {
            _events.emit(ProductListEvent.NavigateToDetail(productId))
        }
    }

    fun onNavigateToForm(productId: ProductId? = null) {
        viewModelScope.launch {
            _events.emit(ProductListEvent.NavigateToForm(productId))
        }
    }
}

sealed class ProductListUiState {
    data object Loading : ProductListUiState()
    data class Success(
        val products: List<Product>,
        val categories: List<Category>,
        val selectedCategoryId: CategoryId?,
        val searchQuery: String,
        val lowStockFilter: Boolean = false
    ) : ProductListUiState()
    data class Empty(val categories: List<Category>) : ProductListUiState()
    data class Error(val message: String) : ProductListUiState()
}

sealed class ProductListEvent {
    data class ShowSnackbar(val message: String) : ProductListEvent()
    data class NavigateToDetail(val productId: ProductId) : ProductListEvent()
    data class NavigateToForm(val productId: ProductId?) : ProductListEvent()
}
