package com.example.inventoryappmultimod.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.barcode.ui.BarcodeScannerScreen
import com.example.inventoryappmultimod.feature.dashboard.ui.DashboardScreen
import com.example.inventoryappmultimod.feature.movement.ui.history.MovementHistoryScreen
import com.example.inventoryappmultimod.feature.movement.ui.stock.StockMovementScreen
import com.example.inventoryappmultimod.feature.product.ui.detail.ProductDetailScreen
import com.example.inventoryappmultimod.feature.product.ui.form.ProductFormScreen
import com.example.inventoryappmultimod.feature.product.ui.list.ProductListScreen
import com.example.inventoryappmultimod.feature.reports.ui.ReportsScreen
import com.example.inventoryappmultimod.feature.statistics.ui.StatisticsScreen

private const val SCANNER_ORIGIN_STOCK_MOVEMENT = "stockMovement"

@Composable
fun InventoryNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: Any = Dashboard
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable<Dashboard> {
            DashboardScreen(
                onNavigateToStockMovement = { movementType ->
                    navController.navigate(StockMovementWithBarcode(movementType = movementType))
                },
                onNavigateToProducts = { lowStock ->
                    navController.navigate(ProductList(initialLowStockFilter = lowStock))
                },
                onNavigateToMovementHistory = { navController.navigate(MovementHistory()) },
                onNavigateToStatistics = { navController.navigate(Statistics) },
                onNavigateToReports = { navController.navigate(Reports) },
                onNavigateToProductDetail = { productId ->
                    navController.navigate(ProductDetail(productId))
                }
            )
        }

        composable<ProductList> { backStackEntry ->
            val route = backStackEntry.toRoute<ProductList>()
            ProductListScreen(
                initialLowStockFilter = route.initialLowStockFilter,
                onNavigateToDetail = { productId -> navController.navigate(ProductDetail(productId.value)) },
                onNavigateToForm = { productId ->
                    navController.navigate(ProductForm(productId = productId?.value))
                },
                onNavigateToScanner = { navController.navigate(BarcodeScanner(mode = "search")) },
                onExportToPdf = { navController.navigate(Reports) }
            )
        }

        composable<ProductDetail> { backStackEntry ->
            val route = backStackEntry.toRoute<ProductDetail>()
            ProductDetailScreen(
                productId = route.productId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = { productId -> navController.navigate(ProductForm(productId = productId)) },
                onNavigateToStockMovement = { productId, movementType ->
                    navController.navigate(
                        StockMovementWithBarcode(scannedProductId = productId, movementType = movementType)
                    )
                },
                onNavigateToMovementHistory = { productId ->
                    navController.navigate(MovementHistory(productId = productId))
                }
            )
        }

        composable<ProductForm> { backStackEntry ->
            val route = backStackEntry.toRoute<ProductForm>()
            ProductFormScreen(
                productId = route.productId,
                scannedBarcode = route.scannedBarcode,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToScanner = { navController.navigate(BarcodeScanner(mode = "assign")) }
            )
        }

        composable<StockMovementWithBarcode> {
            StockMovementScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToScanner = {
                    navController.navigate(
                        BarcodeScanner(mode = "search", origin = SCANNER_ORIGIN_STOCK_MOVEMENT)
                    )
                }
            )
        }

        composable<MovementHistory> {
            MovementHistoryScreen(
                onNavigateBack = { navController.popBackStack() },
                onExportToExcel = { navController.navigate(Reports) }
            )
        }

        composable<BarcodeScanner> { backStackEntry ->
            val route = backStackEntry.toRoute<BarcodeScanner>()
            val fromStockMovement = route.origin == SCANNER_ORIGIN_STOCK_MOVEMENT
            BarcodeScannerScreen(
                mode = route.mode,
                onNavigateBack = { navController.popBackStack() },
                onBarcodeAssigned = { barcode ->
                    navController.popBackStack()
                    navController.navigate(ProductForm(scannedBarcode = barcode))
                },
                onProductFound = { productId ->
                    if (fromStockMovement) {
                        navController.previousBackStackEntry?.savedStateHandle?.set(
                            "scannedProductId",
                            productId
                        )
                        navController.popBackStack()
                    } else {
                        navController.popBackStack()
                        navController.navigate(ProductDetail(productId))
                    }
                },
                onCreateProduct = { barcode ->
                    if (fromStockMovement) {
                        navController.previousBackStackEntry?.savedStateHandle?.set(
                            "scannedBarcode",
                            barcode
                        )
                        navController.popBackStack()
                    } else {
                        navController.popBackStack()
                        navController.navigate(ProductForm(scannedBarcode = barcode))
                    }
                }
            )
        }

        composable<Statistics> {
            StatisticsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable<Reports> {
            ReportsScreen()
        }
    }
}
