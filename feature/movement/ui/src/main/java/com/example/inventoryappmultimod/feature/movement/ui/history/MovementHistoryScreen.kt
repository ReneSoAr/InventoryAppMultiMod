package com.example.inventoryappmultimod.feature.movement.ui.history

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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.filled.ViewWeek
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.inventoryappmultimod.core.ui.components.EmptyStateMessage
import com.example.inventoryappmultimod.core.ui.components.ErrorMessage
import com.example.inventoryappmultimod.core.ui.components.InfoRow
import com.example.inventoryappmultimod.core.ui.components.InventoryTopAppBar
import com.example.inventoryappmultimod.core.ui.components.LoadingIndicator
import com.example.inventoryappmultimod.core.ui.components.SectionTitle
import com.example.inventoryappmultimod.core.ui.components.StatusBadge
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovementHistoryScreen(
    onNavigateBack: () -> Unit,
    onExportToExcel: () -> Unit = {},
    viewModel: MovementHistoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Historial de movimientos",
                onNavigateBack = onNavigateBack,
                actions = {
                    IconButton(onClick = onExportToExcel) {
                        Icon(
                            imageVector = Icons.Default.GridOn,
                            contentDescription = "Exportar Excel",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is MovementHistoryUiState.Loading -> {
                    LoadingIndicator(message = "Cargando...")
                }
                is MovementHistoryUiState.Success -> {
                    MovementHistoryContent(
                        state = state,
                        onFilterToday = viewModel::onFilterToday,
                        onFilterWeek = viewModel::onFilterWeek,
                        onFilterMonth = viewModel::onFilterMonth
                    )
                }
                is MovementHistoryUiState.Error -> {
                    ErrorMessage(
                        message = state.message
                    )
                }
            }
        }
    }
}

@Composable
private fun MovementHistoryContent(
    state: MovementHistoryUiState.Success,
    onFilterToday: () -> Unit,
    onFilterWeek: () -> Unit,
    onFilterMonth: () -> Unit
) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = false,
                onClick = onFilterToday,
                label = { Text("Hoy") },
                leadingIcon = { Icon(Icons.Default.Today, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
            FilterChip(
                selected = false,
                onClick = onFilterWeek,
                label = { Text("Semana") },
                leadingIcon = { Icon(Icons.Default.ViewWeek, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
            FilterChip(
                selected = false,
                onClick = onFilterMonth,
                label = { Text("Mes") },
                leadingIcon = { Icon(Icons.Default.CalendarMonth, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
        }

        Text(
            text = "Período: ${dateFormat.format(Date(state.startDate))} - ${dateFormat.format(Date(state.endDate))}",
            modifier = Modifier.padding(horizontal = 16.dp),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (state.movements.isEmpty()) {
            EmptyStateMessage(
                title = "Sin movimientos",
                description = "No hay movimientos en el período seleccionado",
                modifier = Modifier.weight(1f)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.movements) { movement ->
                    MovementHistoryItem(movement = movement)
                }

                item {
                    PeriodTotalsCard(
                        totalProfit = state.totalProfit,
                        totalQuantity = state.totalQuantity
                    )
                }
            }
        }
    }
}

@Composable
private fun MovementHistoryItem(movement: StockMovement) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    val isEntry = movement.type == MovementType.IN

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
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

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${movement.quantity} × ${movement.product.name}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                movement.note?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
                Text(
                    text = dateFormat.format(Date(movement.date)),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }

            if (!isEntry) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$${String.format("%.2f", movement.totalProfit)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (movement.totalProfit >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "@ $${String.format("%.2f", movement.unitSalePriceAtMoment)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun PeriodTotalsCard(
    totalProfit: Double,
    totalQuantity: Double
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            SectionTitle(title = "Totales del período")
            Spacer(modifier = Modifier.height(8.dp))
            InfoRow(
                label = "Ganancia total:",
                value = "$${String.format("%.2f", totalProfit)}",
                valueColor = if (totalProfit >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
            InfoRow(
                label = "Cantidad total:",
                value = "$totalQuantity"
            )
        }
    }
}
