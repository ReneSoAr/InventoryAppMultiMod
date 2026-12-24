package com.example.inventoryappmultimod.navigation

import kotlinx.serialization.Serializable

@Serializable
data object Dashboard

@Serializable
data class ProductList(val initialLowStockFilter: Boolean = false)

@Serializable
data class ProductDetail(val productId: String)

@Serializable
data class ProductForm(val productId: String? = null, val scannedBarcode: String? = null)

@Serializable
data object StockMovement

@Serializable
data class StockMovementWithBarcode(
    val scannedBarcode: String? = null,
    val scannedProductId: String? = null,
    val movementType: String? = null
)

@Serializable
data class MovementHistory(val productId: String? = null)

@Serializable
data class BarcodeScanner(
    val mode: String,
    val origin: String? = null
)

@Serializable
data object Statistics

@Serializable
data object Reports

@Serializable
data object BusinessList

@Serializable
data class BusinessForm(val businessId: String? = null)

@Serializable
data object CategoryList
