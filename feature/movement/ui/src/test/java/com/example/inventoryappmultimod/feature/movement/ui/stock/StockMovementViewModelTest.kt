package com.example.inventoryappmultimod.feature.movement.ui.stock

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.usecase.RecordStockMovementUseCase
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByBarcodeUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByIdUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductsUseCase
import io.mockk.clearAllMocks
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class StockMovementViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val businessId = BusinessId("business-default")

    private val recordStockMovementUseCase = mockk<RecordStockMovementUseCase>()
    private val getProductByIdUseCase = mockk<GetProductByIdUseCase>()
    private val getProductsUseCase = mockk<GetProductsUseCase>()
    private val getProductByBarcodeUseCase = mockk<GetProductByBarcodeUseCase>()

    @After
    fun tearDown() {
        clearAllMocks()
    }

    private fun createViewModel(savedState: Map<String, Any?> = emptyMap()) = StockMovementViewModel(
        savedStateHandle = SavedStateHandle(savedState),
        recordStockMovementUseCase = recordStockMovementUseCase,
        getProductByIdUseCase = getProductByIdUseCase,
        getProductsUseCase = getProductsUseCase,
        getProductByBarcodeUseCase = getProductByBarcodeUseCase
    )

    private fun product(
        id: String = "product-1",
        name: String = "Arroz",
        barcode: String? = "123456",
        salePrice: Double = 20.0,
        weightedAverageCost: Double = 10.0,
        currentStock: Double = 5.0,
        minStockAlert: Double = 1.0
    ) = Product(
        id = ProductId(id),
        businessId = businessId,
        name = name,
        description = null,
        barcode = barcode,
        category = null,
        salePrice = salePrice,
        weightedAverageCost = weightedAverageCost,
        currentStock = currentStock,
        minStockAlert = minStockAlert,
        photoUri = null,
        createdAt = 0L,
        updatedAt = 0L
    )

    @Test
    fun `no route args loads products and starts IN form`() = runTest(mainDispatcherRule.testDispatcher) {
        val products = listOf(product(id = "p1"), product(id = "p2"))
        every { getProductsUseCase(any()) } returns flowOf(products)

        val viewModel = createViewModel()
        advanceUntilIdle()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(MovementType.IN, state.type)
        assertNull(state.selectedProduct)
        assertEquals(products, state.products)
        assertEquals("", state.salePrice)
        assertEquals("", state.quantity)
        verify(exactly = 0) { getProductByIdUseCase(any()) }
        coVerify(exactly = 0) { getProductByBarcodeUseCase(any(), any()) }
    }

    @Test
    fun `scannedProductId preselects product without loading product list`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1", salePrice = 15.5)
        every { getProductByIdUseCase(ProductId("p1")) } returns flowOf(selected)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1"))
        advanceUntilIdle()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(selected, state.selectedProduct)
        assertEquals("15.5", state.salePrice)
        assertEquals(emptyList<Product>(), state.products)
        assertEquals(MovementType.IN, state.type)
        verify(exactly = 0) { getProductsUseCase(any()) }
    }

    @Test
    fun `unknown scannedProductId shows error`() = runTest(mainDispatcherRule.testDispatcher) {
        every { getProductByIdUseCase(ProductId("missing")) } returns flowOf(null)

        val viewModel = createViewModel(mapOf("scannedProductId" to "missing"))
        advanceUntilIdle()

        assertEquals(StockMovementUiState.Error("Producto no encontrado"), viewModel.uiState.value)
    }

    @Test
    fun `movementType OUT starts form in OUT mode`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1")
        every { getProductByIdUseCase(ProductId("p1")) } returns flowOf(selected)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1", "movementType" to "OUT"))
        advanceUntilIdle()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(MovementType.OUT, state.type)
        assertEquals(selected, state.selectedProduct)
    }

    @Test
    fun `movementType IN starts form in IN mode`() = runTest(mainDispatcherRule.testDispatcher) {
        every { getProductsUseCase(any()) } returns flowOf(emptyList())

        val viewModel = createViewModel(mapOf("movementType" to "IN"))
        advanceUntilIdle()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(MovementType.IN, state.type)
    }

    @Test
    fun `scannedBarcode loads product by barcode`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1", barcode = "123456", salePrice = 18.0)
        coEvery { getProductByBarcodeUseCase(businessId, "123456") } returns selected

        val viewModel = createViewModel(mapOf("scannedBarcode" to "123456"))
        advanceUntilIdle()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(selected, state.selectedProduct)
        assertEquals("18.0", state.salePrice)
        verify(exactly = 0) { getProductsUseCase(any()) }
    }

    @Test
    fun `unknown scannedBarcode emits snackbar and falls back to products`() = runTest(mainDispatcherRule.testDispatcher) {
        val products = listOf(product(id = "p1"))
        coEvery { getProductByBarcodeUseCase(any(), any()) } returns null
        every { getProductsUseCase(any()) } returns flowOf(products)

        val viewModel = createViewModel(mapOf("scannedBarcode" to "missing"))
        viewModel.events.test {
            advanceUntilIdle()
            assertEquals(
                StockMovementEvent.ShowSnackbar("Producto no encontrado para el código: missing"),
                awaitItem()
            )
            cancelAndIgnoreRemainingEvents()
        }

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(products, state.products)
        assertNull(state.selectedProduct)
    }

    @Test
    fun `barcode takes precedence over scannedProductId`() = runTest(mainDispatcherRule.testDispatcher) {
        val byBarcode = product(id = "p-barcode")
        val byId = product(id = "p-id")
        coEvery { getProductByBarcodeUseCase(any(), any()) } returns byBarcode
        every { getProductByIdUseCase(any()) } returns flowOf(byId)

        val viewModel = createViewModel(
            mapOf("scannedBarcode" to "123456", "scannedProductId" to "p-id")
        )
        advanceUntilIdle()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(byBarcode, state.selectedProduct)
        verify(exactly = 0) { getProductByIdUseCase(any()) }
    }

    @Test
    fun `scanner result updates selected product after init`() = runTest(mainDispatcherRule.testDispatcher) {
        val products = listOf(product(id = "p1"))
        val scanned = product(id = "p2", salePrice = 30.0)
        every { getProductsUseCase(any()) } returns flowOf(products)
        every { getProductByIdUseCase(ProductId("p2")) } returns flowOf(scanned)

        val savedStateHandle = SavedStateHandle()
        val viewModel = StockMovementViewModel(
            savedStateHandle = savedStateHandle,
            recordStockMovementUseCase = recordStockMovementUseCase,
            getProductByIdUseCase = getProductByIdUseCase,
            getProductsUseCase = getProductsUseCase,
            getProductByBarcodeUseCase = getProductByBarcodeUseCase
        )
        advanceUntilIdle()
        assertNull((viewModel.uiState.value as StockMovementUiState.Form).selectedProduct)

        savedStateHandle["scannedProductId"] = "p2"
        advanceUntilIdle()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(scanned, state.selectedProduct)
        assertEquals("30.0", state.salePrice)
    }

    @Test
    fun `search filters by name and barcode case insensitively and clears on blank`() = runTest(mainDispatcherRule.testDispatcher) {
        val arroz = product(id = "p1", name = "Arroz Integral", barcode = "111")
        val leche = product(id = "p2", name = "Leche", barcode = "222ABC")
        every { getProductsUseCase(any()) } returns flowOf(listOf(arroz, leche))

        val viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onSearchQueryChange("integral")
        var state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(listOf(arroz), state.searchResults)

        viewModel.onSearchQueryChange("abc")
        state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(listOf(leche), state.searchResults)

        viewModel.onSearchQueryChange("")
        state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(emptyList<Product>(), state.searchResults)
    }

    @Test
    fun `selecting and clearing product updates form`() = runTest(mainDispatcherRule.testDispatcher) {
        val products = listOf(product(id = "p1", salePrice = 12.0))
        every { getProductsUseCase(any()) } returns flowOf(products)

        val viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onProductSelected(products.first())
        var state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(products.first(), state.selectedProduct)
        assertEquals("12.0", state.salePrice)

        viewModel.onClearProduct()
        state = viewModel.uiState.value as StockMovementUiState.Form
        assertNull(state.selectedProduct)
        assertEquals("", state.salePrice)
        assertEquals(emptyMap<String, String>(), state.errors)
    }

    @Test
    fun `previewWAC uses entry cost when stock is zero`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1", currentStock = 0.0, weightedAverageCost = 0.0)
        every { getProductByIdUseCase(any()) } returns flowOf(selected)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1"))
        advanceUntilIdle()

        viewModel.onQuantityChange("4")
        viewModel.onUnitCostChange("10")

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(10.0, state.previewWAC!!, 0.0)
    }

    @Test
    fun `previewWAC uses weighted average when stock exists`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1", currentStock = 10.0, weightedAverageCost = 5.0)
        every { getProductByIdUseCase(any()) } returns flowOf(selected)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1"))
        advanceUntilIdle()

        viewModel.onQuantityChange("10")
        viewModel.onUnitCostChange("15")

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(10.0, state.previewWAC!!, 0.0)
    }

    @Test
    fun `previewProfit computes profit for OUT`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(
            id = "p1",
            salePrice = 20.0,
            weightedAverageCost = 10.0,
            currentStock = 5.0
        )
        every { getProductByIdUseCase(any()) } returns flowOf(selected)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1", "movementType" to "OUT"))
        advanceUntilIdle()

        viewModel.onQuantityChange("2")

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals(20.0, state.previewProfit!!, 0.0)
    }

    @Test
    fun `save without selected product reports product error`() = runTest(mainDispatcherRule.testDispatcher) {
        val products = listOf(product(id = "p1"))
        every { getProductsUseCase(any()) } returns flowOf(products)

        val viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onQuantityChange("2")
        viewModel.onUnitCostChange("3")
        viewModel.onSave()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals("Selecciona un producto", state.errors["product"])
        coVerify(exactly = 0) {
            recordStockMovementUseCase(any(), any(), any(), any(), any(), any(), any())
        }
    }

    @Test
    fun `save with blank quantity and cost reports errors`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1")
        every { getProductByIdUseCase(any()) } returns flowOf(selected)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1"))
        advanceUntilIdle()

        viewModel.onSave()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals("La cantidad debe ser mayor a 0", state.errors["quantity"])
        assertEquals("El costo debe ser mayor o igual a 0", state.errors["unitCost"])
        coVerify(exactly = 0) {
            recordStockMovementUseCase(any(), any(), any(), any(), any(), any(), any())
        }
    }

    @Test
    fun `save OUT rejects quantity above available stock`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1", currentStock = 2.0, salePrice = 20.0)
        every { getProductByIdUseCase(any()) } returns flowOf(selected)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1", "movementType" to "OUT"))
        advanceUntilIdle()

        viewModel.onQuantityChange("3")
        viewModel.onSave()

        val state = viewModel.uiState.value as StockMovementUiState.Form
        assertEquals("Stock insuficiente. Disponible: 2.0", state.errors["quantity"])
        coVerify(exactly = 0) {
            recordStockMovementUseCase(any(), any(), any(), any(), any(), any(), any())
        }
    }

    @Test
    fun `save valid IN invokes use case and navigates back`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1", currentStock = 5.0, weightedAverageCost = 10.0)
        every { getProductByIdUseCase(any()) } returns flowOf(selected)
        coEvery {
            recordStockMovementUseCase(
                businessId = businessId,
                productId = selected.id,
                type = MovementType.IN,
                quantity = 4.0,
                entryCost = 12.0,
                salePrice = null,
                note = null
            )
        } returns Result.success(Unit)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1"))
        advanceUntilIdle()
        viewModel.onQuantityChange("4")
        viewModel.onUnitCostChange("12")

        viewModel.events.test {
            viewModel.onSave()
            advanceUntilIdle()
            assertEquals(StockMovementEvent.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        coVerify(exactly = 1) {
            recordStockMovementUseCase(
                businessId = businessId,
                productId = selected.id,
                type = MovementType.IN,
                quantity = 4.0,
                entryCost = 12.0,
                salePrice = null,
                note = null
            )
        }
    }

    @Test
    fun `save valid OUT invokes use case with sale price and navigates back`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(
            id = "p1",
            salePrice = 20.0,
            weightedAverageCost = 10.0,
            currentStock = 5.0
        )
        every { getProductByIdUseCase(any()) } returns flowOf(selected)
        coEvery {
            recordStockMovementUseCase(
                businessId = businessId,
                productId = selected.id,
                type = MovementType.OUT,
                quantity = 2.0,
                entryCost = null,
                salePrice = 25.0,
                note = "venta"
            )
        } returns Result.success(Unit)

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1", "movementType" to "OUT"))
        advanceUntilIdle()
        viewModel.onQuantityChange("2")
        viewModel.onSalePriceChange("25")
        viewModel.onNoteChange("venta")

        viewModel.events.test {
            viewModel.onSave()
            advanceUntilIdle()
            assertEquals(StockMovementEvent.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        coVerify(exactly = 1) {
            recordStockMovementUseCase(
                businessId = businessId,
                productId = selected.id,
                type = MovementType.OUT,
                quantity = 2.0,
                entryCost = null,
                salePrice = 25.0,
                note = "venta"
            )
        }
    }

    @Test
    fun `save failure emits snackbar with error message`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1")
        every { getProductByIdUseCase(any()) } returns flowOf(selected)
        coEvery {
            recordStockMovementUseCase(
                businessId = businessId,
                productId = selected.id,
                type = MovementType.IN,
                quantity = 1.0,
                entryCost = 5.0,
                salePrice = null,
                note = null
            )
        } returns Result.failure(IllegalStateException("Stock insuficiente"))

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1"))
        advanceUntilIdle()
        viewModel.onQuantityChange("1")
        viewModel.onUnitCostChange("5")

        viewModel.events.test {
            viewModel.onSave()
            advanceUntilIdle()
            assertEquals(StockMovementEvent.ShowSnackbar("Stock insuficiente"), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `save exception emits wrapped snackbar message`() = runTest(mainDispatcherRule.testDispatcher) {
        val selected = product(id = "p1")
        every { getProductByIdUseCase(any()) } returns flowOf(selected)
        coEvery {
            recordStockMovementUseCase(
                businessId = businessId,
                productId = selected.id,
                type = MovementType.IN,
                quantity = 1.0,
                entryCost = 5.0,
                salePrice = null,
                note = null
            )
        } throws IllegalStateException("boom")

        val viewModel = createViewModel(mapOf("scannedProductId" to "p1"))
        advanceUntilIdle()
        viewModel.onQuantityChange("1")
        viewModel.onUnitCostChange("5")

        viewModel.events.test {
            viewModel.onSave()
            advanceUntilIdle()
            assertEquals(StockMovementEvent.ShowSnackbar("Error al guardar: boom"), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
