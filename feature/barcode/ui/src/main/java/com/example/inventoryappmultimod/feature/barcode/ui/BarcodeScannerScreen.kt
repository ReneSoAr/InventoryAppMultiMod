package com.example.inventoryappmultimod.feature.barcode.ui

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.ViewGroup
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.Canvas
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.inventoryappmultimod.core.ui.components.InventoryTopAppBar
import com.example.inventoryappmultimod.core.ui.components.StatusBadge
import com.example.inventoryappmultimod.feature.barcode.data.analyzer.BarcodeAnalyzer
import com.example.inventoryappmultimod.feature.barcode.domain.model.toBarcodeScannerMode
import kotlinx.coroutines.flow.collectLatest
import java.util.concurrent.Executors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarcodeScannerScreen(
    mode: String,
    onNavigateBack: () -> Unit,
    onBarcodeAssigned: (String) -> Unit,
    onProductFound: (String) -> Unit,
    onCreateProduct: (String) -> Unit,
    viewModel: BarcodeScannerViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                    PackageManager.PERMISSION_GRANTED
        )
    }

    var showRationale by remember { mutableStateOf(false) }
    var showManualEntry by remember { mutableStateOf(false) }
    var manualBarcode by remember { mutableStateOf("") }
    var showCreateDialog by remember { mutableStateOf(false) }
    var scannedBarcode by remember { mutableStateOf("") }
    var showErrorDialog by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            hasCameraPermission = true
        } else {
            showRationale = true
        }
    }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is BarcodeScannerEvent.NavigateToProductDetail -> {
                    onProductFound(event.productId)
                }
                is BarcodeScannerEvent.ShowCreateProductDialog -> {
                    scannedBarcode = event.barcode
                    showCreateDialog = true
                }
                is BarcodeScannerEvent.ReturnBarcode -> {
                    onBarcodeAssigned(event.barcode)
                }
                is BarcodeScannerEvent.ShowError -> {
                    errorMessage = event.message
                    showErrorDialog = true
                }
                is BarcodeScannerEvent.Vibrate -> {
                    val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                    vibrator?.let {
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            it.vibrate(VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE))
                        } else {
                            @Suppress("DEPRECATION")
                            it.vibrate(200)
                        }
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Escanear código",
                onNavigateBack = onNavigateBack
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (hasCameraPermission) {
                CameraPreviewWithOverlay(
                    lifecycleOwner = lifecycleOwner,
                    onBarcodeDetected = { barcode ->
                        viewModel.onBarcodeDetected(barcode, mode.toBarcodeScannerMode())
                    },
                    onManualEntry = { showManualEntry = true }
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Permiso de cámara requerido",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Se necesita acceso a la cámara para escanear códigos",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    if (showRationale) {
        PermissionRationaleDialog(
            onConfirm = {
                showRationale = false
                permissionLauncher.launch(Manifest.permission.CAMERA)
            },
            onDismiss = { showRationale = false }
        )
    }

    if (showManualEntry) {
        ManualEntryDialog(
            barcode = manualBarcode,
            onBarcodeChange = { manualBarcode = it },
            onConfirm = {
                showManualEntry = false
                if (manualBarcode.isNotBlank()) {
                    viewModel.onManualEntry(manualBarcode, mode.toBarcodeScannerMode())
                }
            },
            onDismiss = { showManualEntry = false }
        )
    }

    if (showCreateDialog) {
        CreateProductDialog(
            barcode = scannedBarcode,
            onCreate = {
                showCreateDialog = false
                onCreateProduct(scannedBarcode)
            },
            onDismiss = {
                showCreateDialog = false
                viewModel.onDismissDialog()
            }
        )
    }

    if (showErrorDialog) {
        ErrorDialog(
            message = errorMessage,
            onDismiss = {
                showErrorDialog = false
                viewModel.onDismissDialog()
            }
        )
    }
}

@Composable
private fun CameraPreviewWithOverlay(
    lifecycleOwner: LifecycleOwner,
    onBarcodeDetected: (String) -> Unit,
    onManualEntry: () -> Unit
) {
    val context = LocalContext.current
    var camera by remember { mutableStateOf<Camera?>(null) }
    var flashEnabled by remember { mutableStateOf(false) }

    DisposableEffect(lifecycleOwner) {
        onDispose {
            try {
                val cameraProvider = ProcessCameraProvider.getInstance(context).get()
                cameraProvider.unbindAll()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { ctx ->
                val previewView = PreviewView(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                }

                val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                cameraProviderFuture.addListener({
                    val cameraProvider = cameraProviderFuture.get()

                    val preview = Preview.Builder()
                        .build()
                        .also { it.surfaceProvider = previewView.surfaceProvider }

                    val imageAnalysis = ImageAnalysis.Builder()
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build()
                        .also {
                            it.setAnalyzer(
                                Executors.newSingleThreadExecutor(),
                                BarcodeAnalyzer { barcode ->
                                    onBarcodeDetected(barcode)
                                }
                            )
                        }

                    val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

                    try {
                        cameraProvider.unbindAll()
                        camera = cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            cameraSelector,
                            preview,
                            imageAnalysis
                        )
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }, ContextCompat.getMainExecutor(ctx))

                previewView
            },
            modifier = Modifier.fillMaxSize(),
            update = { }
        )

        val overlayColor = Color.Black.copy(alpha = 0.5f)
        val scanWidthPx = with(LocalDensity.current) { 280.dp.toPx() }
        val scanHeightPx = with(LocalDensity.current) { 180.dp.toPx() }
        val cornerRadiusPx = with(LocalDensity.current) { 16.dp.toPx() }

        Canvas(modifier = Modifier.fillMaxSize()) {
            val holeLeft = (size.width - scanWidthPx) / 2
            val holeTop = (size.height - scanHeightPx) / 2

            val rect = Rect(0f, 0f, size.width, size.height)
            val hole = RoundRect(
                left = holeLeft,
                top = holeTop,
                right = holeLeft + scanWidthPx,
                bottom = holeTop + scanHeightPx,
                radiusX = cornerRadiusPx,
                radiusY = cornerRadiusPx
            )
            val path = Path().apply {
                addRect(rect)
                addRoundRect(hole)
                fillType = PathFillType.EvenOdd
            }
            drawPath(path, overlayColor)
        }

        Text(
            text = "Enfoca el código de barras",
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 120.dp),
            color = Color.White,
            style = MaterialTheme.typography.bodyLarge
        )

        Card(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 100.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            StatusBadge(
                text = "Listo para escanear",
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        IconButton(
            onClick = {
                flashEnabled = !flashEnabled
                camera?.cameraControl?.enableTorch(flashEnabled)
            },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = if (flashEnabled) Icons.Default.FlashOn else Icons.Default.FlashOff,
                contentDescription = "Linterna",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }

        TextButton(
            onClick = onManualEntry,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Text("Ingresar manual", color = Color.White)
        }
    }
}

@Composable
private fun PermissionRationaleDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Permiso de cámara") },
        text = { Text("La cámara se usa para escanear códigos de barras de productos.") },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text("Solicitar permiso")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
private fun ManualEntryDialog(
    barcode: String,
    onBarcodeChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ingresar código") },
        text = {
            OutlinedTextField(
                value = barcode,
                onValueChange = onBarcodeChange,
                label = { Text("Código de barras") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                enabled = barcode.isNotBlank()
            ) {
                Text("Aceptar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
private fun CreateProductDialog(
    barcode: String,
    onCreate: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Producto no encontrado") },
        text = {
            Column {
                Text("No existe un producto con este código:")
                Text(
                    text = barcode,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        },
        confirmButton = {
            Button(onClick = onCreate) {
                Text("Crear producto")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Escanear de nuevo")
            }
        }
    )
}

@Composable
private fun ErrorDialog(
    message: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Error") },
        text = { Text(message) },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Aceptar")
            }
        }
    )
}
