package com.example.inventoryappmultimod.feature.dashboard.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.inventoryappmultimod.core.designsystem.theme.Dimens
import com.example.inventoryappmultimod.core.ui.components.ErrorMessage
import com.example.inventoryappmultimod.core.ui.components.InventoryTopAppBar
import com.example.inventoryappmultimod.core.ui.components.LoadingIndicator
import com.example.inventoryappmultimod.core.ui.components.MetricCard
import com.example.inventoryappmultimod.core.ui.components.QuickActionCard
import com.example.inventoryappmultimod.core.ui.components.SectionTitle
import com.example.inventoryappmultimod.core.ui.components.StatusBadge
import com.example.inventoryappmultimod.core.ui.components.StatusDot
import com.example.inventoryappmultimod.feature.movement.domain.model.DashboardMetrics
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToStockMovement: (String) -> Unit,
    onNavigateToProducts: (Boolean) -> Unit,
    onNavigateToMovementHistory: () -> Unit,
    onNavigateToStatistics: () -> Unit,
    onNavigateToReports: () -> Unit,
    onNavigateToProductDetail: (String) -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lowStockProducts by viewModel.getLowStockProducts().collectAsStateWithLifecycle(initialValue = emptyList())

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Dashboard"
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNavigateToStockMovement("OUT") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nueva venta")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is DashboardUiState.Loading -> {
                    LoadingIndicator(message = "Cargando dashboard...")
                }
                is DashboardUiState.Success -> {
                    DashboardContent(
                        metrics = state.metrics,
                        lowStockProducts = lowStockProducts,
                        onNewEntry = { onNavigateToStockMovement("IN") },
                        onNewSale = { onNavigateToStockMovement("OUT") },
                        onViewProducts = { onNavigateToProducts(false) },
                        onViewHistory = onNavigateToMovementHistory,
                        onViewStatistics = onNavigateToStatistics,
                        onViewReports = onNavigateToReports,
                        onGananciaClick = onNavigateToStatistics,
                        onLowStockClick = { onNavigateToProducts(true) },
                        onProductDetailClick = onNavigateToProductDetail
                    )
                }
                is DashboardUiState.Error -> {
                    ErrorMessage(
                        message = state.message
                    )
                }
            }
        }
    }
}

@Composable
private fun DashboardContent(
    metrics: DashboardMetrics,
    lowStockProducts: List<Product>,
    onNewEntry: () -> Unit,
    onNewSale: () -> Unit,
    onViewProducts: () -> Unit,
    onViewHistory: () -> Unit,
    onViewStatistics: () -> Unit,
    onViewReports: () -> Unit,
    onGananciaClick: () -> Unit,
    onLowStockClick: () -> Unit,
    onProductDetailClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(Dimens.spacing_lg),
        verticalArrangement = Arrangement.spacedBy(Dimens.spacing_lg)
    ) {
        item {
            SectionTitle(title = "Métricas del mes")
        }

        item {
            DashboardMetricsSection(
                metrics = metrics,
                onGananciaClick = onGananciaClick,
                onLowStockClick = onLowStockClick
            )
        }

        item {
            SectionTitle(title = "Acciones rápidas")
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(Dimens.spacing_md)) {
                Row(horizontalArrangement = Arrangement.spacedBy(Dimens.spacing_md)) {
                    QuickActionCard(
                        title = "Entrada",
                        onClick = onNewEntry,
                        icon = Icons.Default.AddCircle,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionCard(
                        title = "Venta",
                        onClick = onNewSale,
                        icon = Icons.Default.ShoppingCart,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionCard(
                        title = "Productos",
                        onClick = onViewProducts,
                        icon = Icons.Default.Inventory,
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(Dimens.spacing_md)) {
                    QuickActionCard(
                        title = "Historial",
                        onClick = onViewHistory,
                        icon = Icons.Default.History,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionCard(
                        title = "Estadísticas",
                        onClick = onViewStatistics,
                        icon = Icons.Default.Analytics,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionCard(
                        title = "Reportes",
                        onClick = onViewReports,
                        icon = Icons.Default.Assessment,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (lowStockProducts.isNotEmpty()) {
            item {
                SectionTitle(
                    title = "Por reabastecer",
                    action = {
                        StatusBadge(
                            text = "${lowStockProducts.size}",
                            containerColor = MaterialTheme.colorScheme.errorContainer,
                            contentColor = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                )
            }

            items(lowStockProducts.take(5)) { product ->
                LowStockProductCard(product = product)
            }
        }

        if (metrics.recentMovements.isNotEmpty()) {
            item {
                SectionTitle(title = "Últimos movimientos")
            }

            items(metrics.recentMovements) { movement ->
                MovementItem(
                    movement = movement,
                    onClick = { onProductDetailClick(movement.product.id.value) }
                )
            }
        }
    }
}

@Composable
private fun DashboardMetricsSection(
    metrics: DashboardMetrics,
    onGananciaClick: () -> Unit,
    onLowStockClick: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.spacing_md)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens.spacing_md)
        ) {
            MetricCard(
                title = "Ganancia",
                value = "$${String.format(Locale.getDefault(), "%.2f", metrics.currentMonthProfit)}",
                icon = Icons.Default.KeyboardArrowUp,
                onClick = onGananciaClick,
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
            MetricCard(
                title = "Ventas",
                value = "$${String.format(Locale.getDefault(), "%.2f", metrics.currentMonthSales)}",
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens.spacing_md)
        ) {
            MetricCard(
                title = "Valor inventario",
                value = "$${String.format(Locale.getDefault(), "%.2f", metrics.inventoryValueAtCost)}",
                icon = Icons.Default.Warning,
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
            MetricCard(
                title = "Stock bajo",
                value = "${metrics.lowStockCount}",
                icon = Icons.Default.KeyboardArrowDown,
                onClick = onLowStockClick,
                modifier = Modifier.weight(1f),
                containerColor = if (metrics.lowStockCount > 0) {
                    MaterialTheme.colorScheme.errorContainer
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                contentColor = if (metrics.lowStockCount > 0) {
                    MaterialTheme.colorScheme.onErrorContainer
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}

@Composable
private fun LowStockProductCard(product: Product) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.15f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevation_sm)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.spacing_lg),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatusDot(color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.padding(horizontal = Dimens.spacing_md))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "Stock: ${product.currentStock} / Mín: ${product.minStockAlert}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            StatusBadge(
                text = "Bajo",
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}

@Composable
private fun MovementItem(movement: StockMovement, onClick: () -> Unit = {}) {
    val dateFormat = SimpleDateFormat("dd/MM HH:mm", Locale.getDefault())
    val isEntry = movement.type == MovementType.IN

    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevation_sm)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.spacing_lg),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .padding(end = Dimens.spacing_md),
                contentAlignment = Alignment.Center
            ) {
                StatusBadge(
                    text = if (isEntry) "Entrada" else "Salida",
                    containerColor = if (isEntry) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.secondaryContainer
                    },
                    contentColor = if (isEntry) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    }
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = movement.product.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "${movement.quantity} unidades • ${dateFormat.format(Date(movement.date))}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (!isEntry) {
                Text(
                    text = "+$${String.format(Locale.getDefault(), "%.2f", movement.totalProfit)}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
