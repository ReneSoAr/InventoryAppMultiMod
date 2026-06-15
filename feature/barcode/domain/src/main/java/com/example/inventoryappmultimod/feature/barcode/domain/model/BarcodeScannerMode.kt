package com.example.inventoryappmultimod.feature.barcode.domain.model

sealed class BarcodeScannerMode(val value: String) {
    data object Search : BarcodeScannerMode("search")
    data object Assign : BarcodeScannerMode("assign")
}

fun String.toBarcodeScannerMode(): BarcodeScannerMode = when (this) {
    BarcodeScannerMode.Assign.value -> BarcodeScannerMode.Assign
    else -> BarcodeScannerMode.Search
}
