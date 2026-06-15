package com.example.inventoryappmultimod.feature.product.ui.list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.core.ui.components.EmptyStateMessage
import com.example.inventoryappmultimod.core.ui.components.ErrorMessage
import com.example.inventoryappmultimod.core.ui.components.InventoryTopAppBar
import com.example.inventoryappmultimod.core.ui.components.LoadingIndicator
import com.example.inventoryappmultimod.core.ui.components.OptionsMenu
import com.example.inventoryappmultimod.core.ui.components.StatusBadge
import com.example.inventoryappmultimod.core.ui.components.StatusDot
import com.example.inventoryappmultimod.feature.category.domain.model.Category
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    initialLowStockFilter: Boolean = false,
    onNavigateToDetail: (ProductId) -> Unit,
    onNavigateToForm: (ProductId?) -> Unit,
    onNavigateToScanner: () -> Unit,
    onExportToPdf: () -> Unit = {},
    viewModel: ProductListViewModel = hiltViewModel()
) {
    LaunchedEffect(initialLowStockFilter) {
        if (initialLowStockFilter && !viewModel.uiState.value.let { it is ProductListUiState.Success && it.lowStockFilter }) {
            viewModel.onLowStockFilterToggle()
        }
    }
    
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is ProductListEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
                is ProductListEvent.NavigateToDetail -> onNavigateToDetail(event.productId)
                is ProductListEvent.NavigateToForm -> onNavigateToForm(event.productId)
            }
        }
    }

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Productos",
                actions = {
                    IconButton(onClick = onExportToPdf) {
                        Icon(
                            imageVector = Icons.Default.PictureAsPdf,
                            contentDescription = "Exportar a PDF"
                        )
                    }
                    IconButton(onClick = onNavigateToScanner) {
                        Icon(
                            imageVector = Icons.Default.QrCodeScanner,
                            contentDescription = "Escanear código"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.onNavigateToForm() },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar producto")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is ProductListUiState.Loading -> {
                    LoadingIndicator(message = "Cargando productos...")
                }
                is ProductListUiState.Empty -> {
                    ProductListEmptyState(
                        categories = state.categories,
                        onCategorySelected = { viewModel.onCategorySelected(it) },
                        searchQuery = "",
                        onSearchQueryChange = { viewModel.onSearchQueryChange(it) }
                    )
                }
                is ProductListUiState.Success -> {
                    ProductListContent(
                        products = state.products,
                        categories = state.categories,
                        selectedCategoryId = state.selectedCategoryId,
                        searchQuery = state.searchQuery,
                        onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
                        onCategorySelected = { viewModel.onCategorySelected(it) },
                        lowStockFilter = state.lowStockFilter,
                        onLowStockFilterToggle = { viewModel.onLowStockFilterToggle() },
                        onProductClick = { viewModel.onNavigateToDetail(it) },
                        onDeleteProduct = { viewModel.onDeleteProduct(it) },
                        onEditProduct = { viewModel.onNavigateToForm(it) }
                    )
                }
                is ProductListUiState.Error -> {
                    ErrorMessage(
                        message = state.message
                    )
                }
            }
        }
    }
}

@Composable
private fun ProductListContent(
    products: List<Product>,
    categories: List<Category>,
    selectedCategoryId: CategoryId?,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelected: (CategoryId?) -> Unit,
    lowStockFilter: Boolean,
    onLowStockFilterToggle: () -> Unit,
    onProductClick: (ProductId) -> Unit,
    onDeleteProduct: (ProductId) -> Unit,
    onEditProduct: (ProductId) -> Unit
) {
    Column {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Buscar producto...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { }),
            shape = RoundedCornerShape(12.dp)
        )

        LazyRow(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = selectedCategoryId == null && !lowStockFilter,
                    onClick = {
                        onCategorySelected(null)
                        if (lowStockFilter) onLowStockFilterToggle()
                    },
                    label = { Text("Todos") }
                )
            }
            items(categories, key = { it.id.value }) { category ->
                FilterChip(
                    selected = selectedCategoryId == category.id && !lowStockFilter,
                    onClick = {
                        onCategorySelected(category.id)
                        if (lowStockFilter) onLowStockFilterToggle()
                    },
                    label = { Text(category.name) }
                )
            }
            item {
                FilterChip(
                    selected = lowStockFilter,
                    onClick = { onLowStockFilterToggle() },
                    label = { Text("Stock bajo") }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(products, key = { it.id.value }) { product ->
                ProductListItem(
                    product = product,
                    onClick = { onProductClick(product.id) },
                    onDelete = { onDeleteProduct(product.id) },
                    onEdit = { onEditProduct(product.id) }
                )
            }
        }
    }
}

@Composable
private fun ProductListItem(
    product: Product,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    val isLowStock = product.currentStock <= product.minStockAlert

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (isLowStock) {
                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.15f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProductThumbnail(
                photoUri = product.photoUri,
                cropX = product.photoCropX,
                cropY = product.photoCropY,
                cropScale = product.photoCropScale
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    if (isLowStock) {
                        Spacer(modifier = Modifier.width(8.dp))
                        StatusDot(color = MaterialTheme.colorScheme.error)
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Stock: ${product.currentStock} • $${product.salePrice}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                product.category?.let {
                    Spacer(modifier = Modifier.height(2.dp))
                    StatusBadge(
                        text = it.name,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            OptionsMenu(
                onEdit = onEdit,
                onDelete = onDelete
            )
        }
    }
}

@Composable
private fun ProductThumbnail(
    photoUri: String?,
    cropX: Float? = null,
    cropY: Float? = null,
    cropScale: Float? = null,
    modifier: Modifier = Modifier
) {
    if (photoUri != null) {
        AsyncImage(
            model = photoUri,
            contentDescription = null,
            modifier = modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .graphicsLayer(
                    scaleX = cropScale ?: 1f,
                    scaleY = cropScale ?: 1f,
                    translationX = cropX ?: 0f,
                    translationY = cropY ?: 0f
                ),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ProductListEmptyState(
    categories: List<Category>,
    onCategorySelected: (CategoryId?) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Buscar producto...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        if (categories.isNotEmpty()) {
            LazyRow(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories, key = { it.id.value }) { category ->
                    FilterChip(
                        selected = false,
                        onClick = { onCategorySelected(category.id) },
                        label = { Text(category.name) }
                    )
                }
            }
        }

        EmptyStateMessage(
            title = "No hay productos",
            description = "Toca el botón + para agregar tu primer producto",
            modifier = Modifier.weight(1f)
        )
    }
}
