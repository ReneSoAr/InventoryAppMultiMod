package com.example.inventoryappmultimod.feature.movement.ui.stock

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.inventoryappmultimod.core.designsystem.theme.Dimens
import com.example.inventoryappmultimod.core.ui.components.ErrorMessage
import com.example.inventoryappmultimod.core.ui.components.InfoRow
import com.example.inventoryappmultimod.core.ui.components.InventoryTopAppBar
import com.example.inventoryappmultimod.core.ui.components.LoadingIndicator
import com.example.inventoryappmultimod.core.ui.components.SectionTitle
import com.example.inventoryappmultimod.core.ui.components.StatusBadge
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StockMovementScreen(
    onNavigateBack: () -> Unit,
    onNavigateToScanner: () -> Unit = {},
    scannedBarcode: String? = null,
    scannedProductId: String? = null,
    viewModel: StockMovementViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is StockMovementEvent.NavigateBack -> onNavigateBack()
                is StockMovementEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
            }
        }
    }

    LaunchedEffect(scannedBarcode) {
        scannedBarcode?.let {
            viewModel.onBarcodeScanned(it)
        }
    }

    LaunchedEffect(scannedProductId) {
        scannedProductId?.let {
            viewModel.onProductSelectedById(it)
        }
    }

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Movimiento de stock",
                onNavigateBack = onNavigateBack
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is StockMovementUiState.Loading -> {
                    LoadingIndicator(message = "Cargando...")
                }
                is StockMovementUiState.Form -> {
                    StockMovementForm(
                        state = state,
                        onTypeChange = viewModel::onTypeChange,
                        onProductSelected = viewModel::onProductSelected,
                        onQuantityChange = viewModel::onQuantityChange,
                        onUnitCostChange = viewModel::onUnitCostChange,
                        onSalePriceChange = viewModel::onSalePriceChange,
                        onNoteChange = viewModel::onNoteChange,
                        onSave = viewModel::onSave,
                        onCancel = onNavigateBack,
                        onSearchQueryChange = viewModel::onSearchQueryChange,
                        onNavigateToScanner = onNavigateToScanner,
                        onClearProduct = viewModel::onClearProduct
                    )
                }
                is StockMovementUiState.Error -> {
                    ErrorMessage(
                        message = state.message
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StockMovementForm(
    state: StockMovementUiState.Form,
    onTypeChange: (MovementType) -> Unit,
    onProductSelected: (Product) -> Unit,
    onQuantityChange: (String) -> Unit,
    onUnitCostChange: (String) -> Unit,
    onSalePriceChange: (String) -> Unit,
    onNoteChange: (String) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onNavigateToScanner: () -> Unit,
    onClearProduct: () -> Unit
) {
    val scrollState = rememberScrollState()
    var selectedTab by remember { mutableIntStateOf(if (state.type == MovementType.IN) 0 else 1) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(Dimens.spacing_lg),
        verticalArrangement = Arrangement.spacedBy(Dimens.spacing_lg)
    ) {
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = {
                    selectedTab = 0
                    onTypeChange(MovementType.IN)
                },
                text = { Text("Entrada") },
                icon = { Icon(Icons.Default.ArrowDownward, contentDescription = null) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = {
                    selectedTab = 1
                    onTypeChange(MovementType.OUT)
                },
                text = { Text("Salida") },
                icon = { Icon(Icons.Default.ArrowUpward, contentDescription = null) }
            )
        }

        if (state.selectedProduct == null) {
            SectionTitle(title = "Buscar producto")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.spacing_sm),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = onSearchQueryChange,
                    label = { Text("Nombre o código") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    shape = RoundedCornerShape(Dimens.radius_md)
                )
                IconButton(
                    onClick = onNavigateToScanner,
                    modifier = Modifier.size(Dimens.icon_2xl)
                ) {
                    Icon(
                        imageVector = Icons.Default.QrCodeScanner,
                        contentDescription = "Escanear",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            if (state.searchResults.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevation_md)
                ) {
                    Column(modifier = Modifier.padding(Dimens.spacing_sm)) {
                        state.searchResults.take(5).forEach { product ->
                            DropdownMenuItem(
                                text = {
                                    Column {
                                        Text(
                                            text = product.name,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium
                                        )
                                        Text(
                                            text = "Stock: ${product.currentStock} • $${String.format("%.2f", product.salePrice)}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                },
                                onClick = { onProductSelected(product) }
                            )
                        }
                    }
                }
            } else if (state.searchQuery.isNotBlank() && state.products.isNotEmpty()) {
                Text(
                    text = "No se encontraron resultados",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = Dimens.spacing_lg, top = Dimens.spacing_sm)
                )
            }
        }

        state.selectedProduct?.let { product ->
            SelectedProductCard(
                product = product,
                onChangeProduct = onClearProduct
            )
        }

        state.errors["product"]?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelSmall
            )
        }

        OutlinedTextField(
            value = state.quantity,
            onValueChange = onQuantityChange,
            label = { Text("Cantidad") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            isError = state.errors.containsKey("quantity"),
            supportingText = state.errors["quantity"]?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
            shape = RoundedCornerShape(Dimens.radius_md)
        )

        if (state.type == MovementType.IN) {
            OutlinedTextField(
                value = state.unitCost,
                onValueChange = onUnitCostChange,
                label = { Text("Costo unitario") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                prefix = { Text("$") },
                isError = state.errors.containsKey("unitCost"),
                supportingText = state.errors["unitCost"]?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                shape = RoundedCornerShape(Dimens.radius_md)
            )

            state.previewWAC?.let { wac ->
                PreviewCard(
                    label = "Nuevo costo promedio:",
                    value = "$${String.format("%.2f", wac)}",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        if (state.type == MovementType.OUT) {
            OutlinedTextField(
                value = state.salePrice,
                onValueChange = onSalePriceChange,
                label = { Text("Precio de venta") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                prefix = { Text("$") },
                isError = state.errors.containsKey("salePrice"),
                supportingText = state.errors["salePrice"]?.let { { Text(it, color = MaterialTheme.colorScheme.error) } },
                shape = RoundedCornerShape(Dimens.radius_md)
            )

            state.previewProfit?.let { profit ->
                PreviewCard(
                    label = "Ganancia estimada:",
                    value = "$${String.format("%.2f", profit)}",
                    containerColor = if (profit >= 0) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.errorContainer
                    },
                    contentColor = if (profit >= 0) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onErrorContainer
                    }
                )
            }
        }

        OutlinedTextField(
            value = state.note,
            onValueChange = onNoteChange,
            label = { Text("Nota") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            shape = RoundedCornerShape(Dimens.radius_md)
        )

        Spacer(modifier = Modifier.height(Dimens.spacing_xl))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens.spacing_lg)
        ) {
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.weight(1f)
            ) {
                Text("Cancelar")
            }
            Button(
                onClick = onSave,
                modifier = Modifier.weight(1f)
            ) {
                Text("Guardar")
            }
        }
    }
}

@Composable
private fun SelectedProductCard(
    product: Product,
    onChangeProduct: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevation_md)
    ) {
        Column(
            modifier = Modifier.padding(Dimens.spacing_lg)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = onChangeProduct) {
                    Text("Cambiar")
                }
            }
            Spacer(modifier = Modifier.height(Dimens.spacing_xs))
            InfoRow(
                label = "Stock:",
                value = "${product.currentStock}"
            )
            InfoRow(
                label = "Costo promedio:",
                value = "$${String.format("%.2f", product.weightedAverageCost)}"
            )
        }
    }
}

@Composable
private fun PreviewCard(
    label: String,
    value: String,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevation_sm)
    ) {
        Column(
            modifier = Modifier.padding(Dimens.spacing_lg)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(Dimens.spacing_xs))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                color = contentColor
            )
        }
    }
}
