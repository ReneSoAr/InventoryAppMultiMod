package com.example.inventoryappmultimod.feature.statistics.ui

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.yml.charts.axis.AxisData
import co.yml.charts.common.model.Point
import co.yml.charts.ui.barchart.BarChart
import co.yml.charts.ui.barchart.models.BarChartData
import co.yml.charts.ui.barchart.models.BarData
import co.yml.charts.ui.barchart.models.BarStyle
import com.example.inventoryappmultimod.core.ui.components.EmptyStateMessage
import com.example.inventoryappmultimod.core.ui.components.ErrorMessage
import com.example.inventoryappmultimod.core.ui.components.InventoryTopAppBar
import com.example.inventoryappmultimod.core.ui.components.LoadingIndicator
import com.example.inventoryappmultimod.core.ui.components.MetricCardCompact
import com.example.inventoryappmultimod.core.ui.components.SectionTitle
import com.example.inventoryappmultimod.feature.movement.domain.model.MonthlyProfit
import com.example.inventoryappmultimod.feature.movement.domain.model.StatisticsResult
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    onNavigateBack: () -> Unit,
    viewModel: StatisticsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Estadísticas",
                onNavigateBack = onNavigateBack
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is StatisticsUiState.Loading -> {
                    LoadingIndicator(message = "Cargando estadísticas...")
                }
                is StatisticsUiState.Success -> {
                    StatisticsContent(
                        statistics = state.statistics,
                        selectedFilter = state.selectedFilter,
                        onFilterSelected = { viewModel.onTimeFilterSelected(it) }
                    )
                }
                is StatisticsUiState.Error -> {
                    ErrorMessage(
                        message = state.message
                    )
                }
            }
        }
    }
}

@Composable
private fun StatisticsContent(
    statistics: StatisticsResult,
    selectedFilter: Int,
    onFilterSelected: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionTitle(title = "Período")
        }

        item {
            PeriodFilters(
                selectedFilter = selectedFilter,
                onFilterSelected = onFilterSelected
            )
        }

        item {
            SectionTitle(title = "Ganancias mensuales")
        }

        item {
            if (statistics.monthlyProfits.isNotEmpty()) {
                MonthlyProfitChart(
                    data = statistics.monthlyProfits,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                )
            } else {
                EmptyStateMessage(
                    title = "Sin datos",
                    description = "No hay movimientos en el período seleccionado"
                )
            }
        }

        item {
            SectionTitle(title = "Métricas")
        }

        item {
            MetricsGrid(statistics = statistics)
        }
    }
}

@Composable
private fun PeriodFilters(
    selectedFilter: Int,
    onFilterSelected: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TimeFilterChip(
            label = "3M",
            selected = selectedFilter == 3,
            onClick = { onFilterSelected(3) },
            icon = Icons.Default.CalendarToday
        )
        TimeFilterChip(
            label = "6M",
            selected = selectedFilter == 6,
            onClick = { onFilterSelected(6) },
            icon = Icons.Default.DateRange
        )
        TimeFilterChip(
            label = "1A",
            selected = selectedFilter == 12,
            onClick = { onFilterSelected(12) },
            icon = Icons.Default.CalendarMonth
        )
        TimeFilterChip(
            label = "Todo",
            selected = selectedFilter == 120,
            onClick = { onFilterSelected(120) },
            icon = Icons.Default.Timeline
        )
    }
}

@Composable
private fun TimeFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    )
}

@Composable
private fun MetricsGrid(
    statistics: StatisticsResult
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCardCompact(
                title = "Ganancia promedio",
                value = "$${String.format(Locale.getDefault(), "%.2f", statistics.averageMonthlyProfit)}",
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
            MetricCardCompact(
                title = "Mejor mes",
                value = statistics.bestMonth?.let { "${monthName(it.month)} ${it.year}" } ?: "N/A",
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCardCompact(
                title = "Más vendido",
                value = statistics.topSellingProduct?.productName ?: "N/A",
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
            MetricCardCompact(
                title = "Más rentable",
                value = statistics.topProfitableProduct?.productName ?: "N/A",
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MonthlyProfitChart(
    data: List<MonthlyProfit>,
    modifier: Modifier = Modifier
) {
    val barData = data.mapIndexed { index, profit ->
        BarData(
            point = Point(index.toFloat(), profit.totalProfit.toFloat()),
            label = "${profit.month}/${profit.year}",
            color = if (profit.totalProfit >= 0) Color(0xFF4CAF50) else Color(0xFFF44336)
        )
    }

    val maxValue = data.maxOfOrNull { kotlin.math.abs(it.totalProfit).toFloat() } ?: 0f
    val ySteps = 5
    val stepValue = if (maxValue > 0) maxValue / ySteps else 1f

    val xAxisData = AxisData.Builder()
        .axisStepSize(30.dp)
        .steps(data.size - 1)
        .labelData { i -> data.getOrNull(i)?.let { "${it.month}/${it.year % 100}" } ?: "" }
        .build()

    val yAxisData = AxisData.Builder()
        .steps(ySteps)
        .labelData { i -> "${(stepValue * i).toInt()}" }
        .build()

    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            BarChart(
                modifier = Modifier.fillMaxSize(),
                barChartData = BarChartData(
                    chartData = barData,
                    xAxisData = xAxisData,
                    yAxisData = yAxisData,
                    barStyle = BarStyle(
                        barWidth = 20.dp,
                        selectionHighlightData = null
                    )
                )
            )
        }
    }
}

private fun monthName(month: Int): String = when (month) {
    1 -> "Ene"
    2 -> "Feb"
    3 -> "Mar"
    4 -> "Abr"
    5 -> "May"
    6 -> "Jun"
    7 -> "Jul"
    8 -> "Ago"
    9 -> "Sep"
    10 -> "Oct"
    11 -> "Nov"
    12 -> "Dic"
    else -> ""
}
