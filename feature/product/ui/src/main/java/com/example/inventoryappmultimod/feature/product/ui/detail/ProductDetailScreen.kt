package com.example.inventoryappmultimod.feature.product.ui.detail

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Crop
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.inventoryappmultimod.core.designsystem.theme.Dimens
import com.example.inventoryappmultimod.core.ui.components.ErrorMessage
import com.example.inventoryappmultimod.core.ui.components.ImageCropEditor
import com.example.inventoryappmultimod.core.ui.components.ImageViewerDialog
import com.example.inventoryappmultimod.core.ui.components.InfoRow
import com.example.inventoryappmultimod.core.ui.components.InventoryTopAppBar
import com.example.inventoryappmultimod.core.ui.components.LoadingIndicator
import com.example.inventoryappmultimod.core.ui.components.SectionTitle
import com.example.inventoryappmultimod.core.ui.components.StatusBadge
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import kotlinx.coroutines.flow.collectLatest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productId: String,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: (String) -> Unit,
    onNavigateToStockMovement: (String, String) -> Unit,
    onNavigateToMovementHistory: (String) -> Unit,
    viewModel: ProductDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val pickImageLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            viewModel.onImageSelected(it.toString())
        }
    }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is ProductDetailEvent.NavigateBack -> onNavigateBack()
                is ProductDetailEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
                is ProductDetailEvent.NavigateToEdit -> onNavigateToEdit(event.productId)
                is ProductDetailEvent.NavigateToStockMovement -> onNavigateToStockMovement(
                    event.productId,
                    event.type
                )

                is ProductDetailEvent.NavigateToMovementHistory -> onNavigateToMovementHistory(event.productId)
            }
        }
    }

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Detalle del producto",
                onNavigateBack = onNavigateBack
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.onNavigateToEdit() },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Edit, contentDescription = "Editar")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val state = uiState) {
                is ProductDetailUiState.Loading -> {
                    LoadingIndicator(message = "Cargando...")
                }

                is ProductDetailUiState.Success -> {
                    ProductDetailContent(
                        product = state.product,
                        onDeleteClick = { showDeleteDialog = true },
                        onRegisterEntry = viewModel::onNavigateToStockEntry,
                        onRegisterSale = viewModel::onNavigateToStockSale,
                        onViewHistory = viewModel::onNavigateToHistory,
                        onEditImage = {
                            pickImageLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        onCropSaved = { cropX, cropY, cropScale ->
                            viewModel.onCropSaved(cropX, cropY, cropScale)
                        }
                    )
                }

                is ProductDetailUiState.Error -> {
                    ErrorMessage(
                        message = state.message
                    )
                }
            }
        }
    }

    if (showDeleteDialog) {
        DeleteProductDialog(
            onConfirm = {
                showDeleteDialog = false
                viewModel.onDeleteProduct()
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

@Composable
private fun ProductDetailContent(
    product: Product,
    onDeleteClick: () -> Unit,
    onRegisterEntry: () -> Unit,
    onRegisterSale: () -> Unit,
    onViewHistory: () -> Unit,
    onEditImage: () -> Unit,
    onCropSaved: (Float, Float, Float) -> Unit
) {
    val scrollState = rememberScrollState()
    val grossProfit = product.salePrice - product.weightedAverageCost
    val marginPercent = if (product.salePrice > 0) {
        (grossProfit / product.salePrice) * 100
    } else 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(Dimens.spacing_lg),
        verticalArrangement = Arrangement.spacedBy(Dimens.spacing_lg)
    ) {
        ProductImage(
            photoUri = product.photoUri,
            cropX = product.photoCropX,
            cropY = product.photoCropY,
            cropScale = product.photoCropScale,
            onEditImage = onEditImage,
            onCropSaved = onCropSaved
        )

        Text(
            text = product.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        product.category?.let {
            StatusBadge(
                text = it.name,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        product.description?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        product.barcode?.let {
            InfoRow(
                label = "Código de barras:",
                value = it
            )
        }

        FinancialInfoCard(
            product = product,
            grossProfit = grossProfit,
            marginPercent = marginPercent
        )

        ActionsCard(
            onRegisterEntry = onRegisterEntry,
            onRegisterSale = onRegisterSale,
            onViewHistory = onViewHistory
        )

        val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        InfoRow(
            label = "Creado:",
            value = dateFormat.format(Date(product.createdAt)),
            valueColor = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(Dimens.spacing_lg))

        OutlinedButton(
            onClick = onDeleteClick,
            modifier = Modifier.fillMaxWidth(),
            colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            )
        ) {
            Icon(Icons.Default.Delete, contentDescription = null)
            Spacer(modifier = Modifier.size(Dimens.spacing_sm))
            Text("Eliminar producto")
        }
    }
}

@Composable
private fun ProductImage(
    photoUri: String?,
    cropX: Float?,
    cropY: Float?,
    cropScale: Float?,
    onEditImage: () -> Unit,
    onCropSaved: (Float, Float, Float) -> Unit
) {
    var showFullscreen by remember { mutableStateOf(false) }
    var showCropEditor by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        if (photoUri != null) {
            Box(
                modifier = Modifier
                    .size(Dimens.image_md)
                    .clip(RoundedCornerShape(Dimens.radius_lg))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable { showFullscreen = true },
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = photoUri,
                    contentDescription = "Imagen del producto",
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer(
                            scaleX = cropScale ?: 1f,
                            scaleY = cropScale ?: 1f,
                            translationX = cropX ?: 0f,
                            translationY = cropY ?: 0f
                        ),
                    contentScale = ContentScale.Crop
                )
                IconButton(
                    onClick = { showCropEditor = true },
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(Dimens.spacing_sm)
                        .size(Dimens.button_height)
                        .clip(RoundedCornerShape(Dimens.radius_sm))
                        .background(MaterialTheme.colorScheme.scrim)
                ) {
                    Icon(
                        imageVector = Icons.Default.Crop,
                        contentDescription = "Editar imagen",
                        tint = Color.White,
                        modifier = Modifier.size(Dimens.icon_sm)
                    )
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(Dimens.spacing_sm)
                        .size(Dimens.overlay_icon_size)
                        .clip(RoundedCornerShape(Dimens.radius_sm))
                        .background(MaterialTheme.colorScheme.scrim),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ZoomIn,
                        contentDescription = "Ampliar",
                        tint = Color.White,
                        modifier = Modifier.size(Dimens.icon_sm)
                    )
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .size(Dimens.image_md)
                    .clip(RoundedCornerShape(Dimens.radius_lg))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable(onClick = onEditImage),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = null,
                        modifier = Modifier.size(Dimens.icon_4xl),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.height(Dimens.spacing_md))
                    Text(
                        text = "Toca para agregar foto",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }

    if (showFullscreen && photoUri != null) {
        ImageViewerDialog(
            photoUri = photoUri,
            onDismiss = { showFullscreen = false }
        )
    }

    if (showCropEditor && photoUri != null) {
        ImageCropEditor(
            photoUri = photoUri,
            initialCropX = cropX,
            initialCropY = cropY,
            initialCropScale = cropScale,
            onDismiss = { showCropEditor = false },
            onSave = { newCropX, newCropY, newCropScale ->
                onCropSaved(newCropX, newCropY, newCropScale)
                showCropEditor = false
            }
        )
    }
}

@Composable
private fun FinancialInfoCard(
    product: Product,
    grossProfit: Double,
    marginPercent: Double
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevation_md)
    ) {
        Column(
            modifier = Modifier.padding(Dimens.spacing_lg)
        ) {
            SectionTitle(title = "Información financiera")
            Spacer(modifier = Modifier.height(Dimens.spacing_sm))
            InfoRow(label = "Stock:", value = "${product.currentStock}")
            InfoRow(
                label = "Costo promedio:",
                value = "$${String.format("%.2f", product.weightedAverageCost)}"
            )
            InfoRow(
                label = "Precio de venta:",
                value = "$${String.format("%.2f", product.salePrice)}"
            )
            InfoRow(
                label = "Ganancia por unidad:",
                value = "$${String.format("%.2f", grossProfit)}",
                valueColor = if (grossProfit >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
            InfoRow(
                label = "Margen bruto:",
                value = "${String.format("%.1f", marginPercent)}%"
            )
            InfoRow(
                label = "Stock mínimo:",
                value = "${product.minStockAlert}"
            )
        }
    }
}

@Composable
private fun ActionsCard(
    onRegisterEntry: () -> Unit,
    onRegisterSale: () -> Unit,
    onViewHistory: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevation_md)
    ) {
        Column(
            modifier = Modifier.padding(Dimens.spacing_lg),
            verticalArrangement = Arrangement.spacedBy(Dimens.spacing_sm)
        ) {
            SectionTitle(title = "Acciones rápidas")
            Spacer(modifier = Modifier.height(Dimens.spacing_sm))
            Button(
                onClick = onRegisterEntry,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.size(Dimens.spacing_sm))
                Text("Registrar entrada")
            }
            Button(
                onClick = onRegisterSale,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.ShoppingCart, contentDescription = null)
                Spacer(modifier = Modifier.size(Dimens.spacing_sm))
                Text("Registrar venta")
            }
            OutlinedButton(
                onClick = onViewHistory,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.History, contentDescription = null)
                Spacer(modifier = Modifier.size(Dimens.spacing_sm))
                Text("Ver historial")
            }
        }
    }
}

@Composable
private fun DeleteProductDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Eliminar producto") },
        text = { Text("¿Estás seguro de que deseas eliminar este producto? Esta acción no se puede deshacer.") },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Eliminar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
