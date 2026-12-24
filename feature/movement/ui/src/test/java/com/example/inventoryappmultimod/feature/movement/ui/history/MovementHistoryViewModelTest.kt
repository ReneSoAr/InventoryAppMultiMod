package com.example.inventoryappmultimod.feature.movement.ui.history

import androidx.lifecycle.SavedStateHandle
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.core.common.StockMovementId
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.movement.domain.usecase.GetStockMovementsUseCase
import com.example.inventoryappmultimod.feature.movement.ui.stock.MainDispatcherRule
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MovementHistoryViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val businessId = BusinessId("business-default")

    private val getStockMovementsUseCase = mockk<GetStockMovementsUseCase>()

    @After
    fun tearDown() {
        clearAllMocks()
    }

    private fun createViewModel(savedState: Map<String, Any?> = emptyMap()) = MovementHistoryViewModel(
        savedStateHandle = SavedStateHandle(savedState),
        getStockMovementsUseCase = getStockMovementsUseCase
    )

    private fun product(id: String = "product-1") = Product(
        id = ProductId(id),
        businessId = businessId,
        name = "Arroz",
        description = null,
        barcode = null,
        category = null,
        salePrice = 20.0,
        weightedAverageCost = 10.0,
        currentStock = 5.0,
        minStockAlert = 1.0,
        photoUri = null,
        createdAt = 0L,
        updatedAt = 0L
    )

    private fun movement(
        id: String = "movement-1",
        productId: String = "product-1",
        type: MovementType = MovementType.OUT,
        quantity: Double = 2.0,
        totalProfit: Double = 20.0
    ) = StockMovement(
        id = StockMovementId(id),
        businessId = businessId,
        product = product(productId),
        type = type,
        quantity = quantity,
        unitCostAtMoment = 10.0,
        unitSalePriceAtMoment = 20.0,
        totalProfit = totalProfit,
        date = 0L,
        note = null
    )

    @Test
    fun `route productId filters movements by product`() = runTest(mainDispatcherRule.testDispatcher) {
        val movements = listOf(movement(productId = "p1"))
        every {
            getStockMovementsUseCase(
                businessId = businessId,
                productId = ProductId("p1"),
                startDate = any(),
                endDate = any()
            )
        } returns flowOf(movements)

        val viewModel = createViewModel(mapOf("productId" to "p1"))
        advanceUntilIdle()

        val state = viewModel.uiState.value as MovementHistoryUiState.Success
        assertEquals(movements, state.movements)
        assertEquals(20.0, state.totalProfit, 0.0)
        assertEquals(2.0, state.totalQuantity, 0.0)
        verify(exactly = 1) {
            getStockMovementsUseCase(
                businessId = businessId,
                productId = ProductId("p1"),
                startDate = any(),
                endDate = any()
            )
        }
    }

    @Test
    fun `missing route productId loads global movements`() = runTest(mainDispatcherRule.testDispatcher) {
        val movements = listOf(movement(id = "m1"), movement(id = "m2", type = MovementType.IN, totalProfit = 0.0))
        every {
            getStockMovementsUseCase(
                businessId = businessId,
                productId = null,
                startDate = any(),
                endDate = any()
            )
        } returns flowOf(movements)

        val viewModel = createViewModel()
        advanceUntilIdle()

        val state = viewModel.uiState.value as MovementHistoryUiState.Success
        assertEquals(movements, state.movements)
        assertEquals(20.0, state.totalProfit, 0.0)
        assertEquals(4.0, state.totalQuantity, 0.0)
        verify(exactly = 1) {
            getStockMovementsUseCase(
                businessId = businessId,
                productId = null,
                startDate = any(),
                endDate = any()
            )
        }
    }

    @Test
    fun `product filter change reloads movements with new product`() = runTest(mainDispatcherRule.testDispatcher) {
        every {
            getStockMovementsUseCase(
                businessId = businessId,
                productId = null,
                startDate = any(),
                endDate = any()
            )
        } returns flowOf(listOf(movement(id = "m1", productId = "p1")))
        val p2Movements = listOf(movement(id = "m2", productId = "p2"))
        every {
            getStockMovementsUseCase(
                businessId = businessId,
                productId = ProductId("p2"),
                startDate = any(),
                endDate = any()
            )
        } returns flowOf(p2Movements)

        val viewModel = createViewModel()
        advanceUntilIdle()
        viewModel.onProductFilterChanged(ProductId("p2"))
        advanceUntilIdle()

        val state = viewModel.uiState.value as MovementHistoryUiState.Success
        assertEquals(p2Movements, state.movements)
        verify(exactly = 1) {
            getStockMovementsUseCase(
                businessId = businessId,
                productId = ProductId("p2"),
                startDate = any(),
                endDate = any()
            )
        }
    }
}
