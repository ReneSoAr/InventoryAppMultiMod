package com.example.inventoryappmultimod.core.ui.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

@Composable
fun ImageCropper(
    sourceUri: String,
    onCropped: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var bitmap by remember(sourceUri) { mutableStateOf<Bitmap?>(null) }
    var loadFailed by remember(sourceUri) { mutableStateOf(false) }

    LaunchedEffect(sourceUri) {
        val decoded = withContext(Dispatchers.IO) {
            decodeBitmap(context, sourceUri)
        }
        bitmap = decoded
        loadFailed = decoded == null
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
            dismissOnBackPress = true,
            dismissOnClickOutside = false
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            val loaded = bitmap
            when {
                loaded != null -> CropperContent(
                    bitmap = loaded,
                    onCancel = onDismiss,
                    onCropped = onCropped
                )

                loadFailed -> Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "No se pudo cargar la imagen",
                        color = Color.White
                    )
                    OutlinedButton(onClick = onDismiss) {
                        Text("Cerrar")
                    }
                }

                else -> CircularProgressIndicator(color = Color.White)
            }
        }
    }
}

@Composable
private fun CropperContent(
    bitmap: Bitmap,
    onCancel: () -> Unit,
    onCropped: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val imageBitmap = remember(bitmap) { bitmap.asImageBitmap() }
    var zoom by remember(bitmap) { mutableFloatStateOf(1f) }
    var offset by remember(bitmap) { mutableStateOf(Offset.Zero) }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Text(
            text = "Recortar imagen",
            color = Color.White,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
        )
            val density = LocalDensity.current
            val frameWidth = constraints.maxWidth.toFloat()
            val frameHeight = constraints.maxHeight.toFloat()
            val imageWidth = bitmap.width.toFloat()
            val imageHeight = bitmap.height.toFloat()
            val baseScale = min(frameWidth / imageWidth, frameHeight / imageHeight)
            val marginPx = with(density) { 16.dp.toPx() }
            val cropSide = (min(frameWidth, frameHeight) - marginPx * 2f).coerceAtLeast(1f)
            val cropLeft = (frameWidth - cropSide) / 2f
            val cropTop = (frameHeight - cropSide) / 2f
            val minZoom = max(
                1f,
                max(
                    cropSide / (imageWidth * baseScale),
                    cropSide / (imageHeight * baseScale)
                )
            )

            fun clampOffset(zoomValue: Float, value: Offset): Offset {
                val displayedWidth = imageWidth * baseScale * zoomValue
                val displayedHeight = imageHeight * baseScale * zoomValue
                val centerX = frameWidth / 2f
                val centerY = frameHeight / 2f
                val minX = (cropLeft + cropSide) - centerX - displayedWidth / 2f
                val maxX = cropLeft - centerX + displayedWidth / 2f
                val minY = (cropTop + cropSide) - centerY - displayedHeight / 2f
                val maxY = cropTop - centerY + displayedHeight / 2f
                return Offset(
                    value.x.coerceIn(minX, maxX),
                    value.y.coerceIn(minY, maxY)
                )
            }

            LaunchedEffect(minZoom) {
                zoom = zoom.coerceAtLeast(minZoom)
                offset = clampOffset(zoom, offset)
            }

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(bitmap, frameWidth, frameHeight) {
                        detectTransformGestures { centroid, pan, gestureZoom, _ ->
                            val newZoom = (zoom * gestureZoom).coerceAtLeast(minZoom)
                            val center = Offset(frameWidth / 2f, frameHeight / 2f)
                            val ratio = newZoom / zoom
                            val newOffset =
                                centroid - center - (centroid - center - offset) * ratio + pan
                            zoom = newZoom
                            offset = clampOffset(newZoom, newOffset)
                        }
                    }
            ) {
                val displayedWidth = imageWidth * baseScale * zoom
                val displayedHeight = imageHeight * baseScale * zoom
                val left = size.width / 2f + offset.x - displayedWidth / 2f
                val top = size.height / 2f + offset.y - displayedHeight / 2f

                drawImage(
                    image = imageBitmap,
                    srcSize = IntSize(bitmap.width, bitmap.height),
                    dstOffset = IntOffset(left.roundToInt(), top.roundToInt()),
                    dstSize = IntSize(
                        displayedWidth.roundToInt().coerceAtLeast(1),
                        displayedHeight.roundToInt().coerceAtLeast(1)
                    ),
                    filterQuality = FilterQuality.High
                )

                val dim = Color.Black.copy(alpha = 0.55f)
                drawRect(
                    color = dim,
                    topLeft = Offset.Zero,
                    size = Size(size.width, cropTop)
                )
                drawRect(
                    color = dim,
                    topLeft = Offset(0f, cropTop + cropSide),
                    size = Size(size.width, size.height - cropTop - cropSide)
                )
                drawRect(
                    color = dim,
                    topLeft = Offset(0f, cropTop),
                    size = Size(cropLeft, cropSide)
                )
                drawRect(
                    color = dim,
                    topLeft = Offset(cropLeft + cropSide, cropTop),
                    size = Size(size.width - cropLeft - cropSide, cropSide)
                )
                drawRect(
                    color = Color.White,
                    topLeft = Offset(cropLeft, cropTop),
                    size = Size(cropSide, cropSide),
                    style = Stroke(width = 2.dp.toPx())
                )
            }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (error != null) {
                Text(
                    text = error.orEmpty(),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onCancel,
                    enabled = !saving,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancelar", color = Color.White)
                }

                Button(
                    onClick = {
                        if (saving) return@Button
                        saving = true
                        error = null
                        scope.launch {
                            val result = withContext(Dispatchers.IO) {
                                runCatching {
                                    val cropped = cropBitmap(
                                        bitmap = bitmap,
                                        baseScale = baseScale,
                                        zoom = zoom,
                                        offset = offset,
                                        frameWidth = frameWidth,
                                        frameHeight = frameHeight,
                                        cropLeft = cropLeft,
                                        cropTop = cropTop,
                                        cropSide = cropSide
                                    )
                                    saveCroppedBitmap(context, cropped)
                                }.getOrNull()
                            }
                            saving = false
                            if (result != null) {
                                onCropped(result)
                            } else {
                                error = "No se pudo guardar el recorte"
                            }
                        }
                    },
                    enabled = !saving,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (saving) "Guardando..." else "Guardar")
                }
            }
        }
    }
}

private fun cropBitmap(
    bitmap: Bitmap,
    baseScale: Float,
    zoom: Float,
    offset: Offset,
    frameWidth: Float,
    frameHeight: Float,
    cropLeft: Float,
    cropTop: Float,
    cropSide: Float
): Bitmap {
    val scale = baseScale * zoom
    val rawLeft = (((cropLeft - frameWidth / 2f - offset.x) / scale) + bitmap.width / 2f).roundToInt()
    val rawTop = (((cropTop - frameHeight / 2f - offset.y) / scale) + bitmap.height / 2f).roundToInt()
    val size = (cropSide / scale).roundToInt()
        .coerceAtLeast(1)
        .coerceAtMost(min(bitmap.width, bitmap.height))
    val left = rawLeft.coerceIn(0, bitmap.width - size)
    val top = rawTop.coerceIn(0, bitmap.height - size)
    return Bitmap.createBitmap(bitmap, left, top, size, size)
}

private fun saveCroppedBitmap(context: Context, bitmap: Bitmap): String {
    val directory = File(context.filesDir, "cropped_images").apply { mkdirs() }
    val file = File(directory, "crop_${System.currentTimeMillis()}.jpg")
    FileOutputStream(file).use { output ->
        if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 90, output)) {
            throw IllegalStateException("No se pudo comprimir la imagen")
        }
    }
    return Uri.fromFile(file).toString()
}

private fun decodeBitmap(context: Context, uriString: String): Bitmap? = runCatching {
    val uri = Uri.parse(uriString)
    val isContent = uri.scheme == "content"
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        val source = if (isContent) {
            ImageDecoder.createSource(context.contentResolver, uri)
        } else {
            ImageDecoder.createSource(File(uri.path ?: uriString))
        }
        ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
            decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
        }
    } else {
        val stream = if (isContent) {
            context.contentResolver.openInputStream(uri)
        } else {
            FileInputStream(File(uri.path ?: uriString))
        }
        stream?.use { BitmapFactory.decodeStream(it) }
    }
}.getOrNull()
