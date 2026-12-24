package com.example.inventoryappmultimod.feature.movement.domain.usecase

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.core.common.transaction.TransactionRunner
import com.example.inventoryappmultimod.feature.movement.domain.model.MovementType
import com.example.inventoryappmultimod.feature.movement.domain.model.StockMovement
import com.example.inventoryappmultimod.feature.movement.domain.repository.StockMovementRepository
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.repository.ProductRepository
import io.mockk.clearAllMocks
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RecordStockMovementUseCaseTest {

    private val businessId = BusinessId("business-default")

    private val productRepository = mockk<ProductRepository>()
    private val movementRepository = mockk<StockMovementRepository>()

    private var inTransaction = false
    private val calls = mutableListOf<String>()

    private val transactionRunner = object : TransactionRunner {
        override suspend fun <T> runInTransaction(block: suspend () -> T): T {
            inTransaction = true
            try {
                return block()
            } finally {
                inTransaction = false
            }
        }
    }

    private val useCase = RecordStockMovementUseCase(
        productRepository = productRepository,
        movementRepository = movementRepository,
        transactionRunner = transactionRunner
    )

    @After
    fun tearDown() {
        clearAllMocks()
        calls.clear()
    }

    private fun product(
        id: String = "product-1",
        salePrice: Double = 20.0,
        weightedAverageCost: Double = 10.0,
        currentStock: Double = 5.0
    ) = Product(
        id = ProductId(id),
        businessId = businessId,
        name = "Arroz",
        description = null,
        barcode = null,
        category = null,
        salePrice = salePrice,
        weightedAverageCost = weightedAverageCost,
        currentStock = currentStock,
        minStockAlert = 1.0,
        photoUri = null,
        createdAt = 0L,
        updatedAt = 0L
    )

    private fun stubProduct(product: Product) {
        every { productRepository.getById(product.id) } returns flowOf(product)
        coEvery { productRepository.update(any()) } answers {
            calls += "update(inTransaction=$inTransaction)"
        }
        coEvery { movementRepository.insert(any()) } answers {
            calls += "insert(inTransaction=$inTransaction)"
        }
    }

    @Test
    fun `IN movement updates product and inserts movement in same transaction`() = runTest {
        val existing = product(currentStock = 5.0, weightedAverageCost = 10.0)
        stubProduct(existing)
        val updatedSlot = slot<Product>()
        val movementSlot = slot<StockMovement>()
        coEvery { productRepository.update(capture(updatedSlot)) } answers {
            calls += "update(inTransaction=$inTransaction)"
        }
        coEvery { movementRepository.insert(capture(movementSlot)) } answers {
            calls += "insert(inTransaction=$inTransaction)"
        }

        val result = useCase(
            businessId = businessId,
            productId = existing.id,
            type = MovementType.IN,
            quantity = 4.0,
            entryCost = 12.0,
            note = "compra"
        )

        assertTrue(result.isSuccess)
        assertEquals(listOf("update(inTransaction=true)", "insert(inTransaction=true)"), calls)
        assertEquals(9.0, updatedSlot.captured.currentStock, 0.0)
        assertEquals((5.0 * 10.0 + 4.0 * 12.0) / 9.0, updatedSlot.captured.weightedAverageCost, 0.0001)
        assertEquals(MovementType.IN, movementSlot.captured.type)
        assertEquals(4.0, movementSlot.captured.quantity, 0.0)
        assertEquals("compra", movementSlot.captured.note)
        assertEquals(0.0, movementSlot.captured.totalProfit, 0.0)
    }

    @Test
    fun `OUT movement updates product and inserts movement in same transaction`() = runTest {
        val existing = product(salePrice = 20.0, weightedAverageCost = 10.0, currentStock = 5.0)
        stubProduct(existing)
        val updatedSlot = slot<Product>()
        val movementSlot = slot<StockMovement>()
        coEvery { productRepository.update(capture(updatedSlot)) } answers {
            calls += "update(inTransaction=$inTransaction)"
        }
        coEvery { movementRepository.insert(capture(movementSlot)) } answers {
            calls += "insert(inTransaction=$inTransaction)"
        }

        val result = useCase(
            businessId = businessId,
            productId = existing.id,
            type = MovementType.OUT,
            quantity = 2.0,
            salePrice = 25.0,
            note = "venta"
        )

        assertTrue(result.isSuccess)
        assertEquals(listOf("update(inTransaction=true)", "insert(inTransaction=true)"), calls)
        assertEquals(3.0, updatedSlot.captured.currentStock, 0.0)
        assertEquals(MovementType.OUT, movementSlot.captured.type)
        assertEquals(2.0, movementSlot.captured.quantity, 0.0)
        assertEquals(25.0, movementSlot.captured.unitSalePriceAtMoment, 0.0)
        assertEquals(30.0, movementSlot.captured.totalProfit, 0.0)
        assertEquals("venta", movementSlot.captured.note)
    }

    @Test
    fun `failed movement insert returns failure inside transaction`() = runTest {
        val existing = product()
        stubProduct(existing)
        coEvery { movementRepository.insert(any()) } answers {
            calls += "insert(inTransaction=$inTransaction)"
            throw IllegalStateException("disk full")
        }

        val result = useCase(
            businessId = businessId,
            productId = existing.id,
            type = MovementType.OUT,
            quantity = 1.0,
            salePrice = 20.0
        )

        assertTrue(result.isFailure)
        assertEquals("disk full", result.exceptionOrNull()?.message)
        assertEquals(listOf("update(inTransaction=true)", "insert(inTransaction=true)"), calls)
        assertEquals(false, inTransaction)
    }

    @Test
    fun `invalid quantity fails before touching repositories`() = runTest {
        val existing = product()
        every { productRepository.getById(existing.id) } returns flowOf(existing)

        val result = useCase(
            businessId = businessId,
            productId = existing.id,
            type = MovementType.OUT,
            quantity = 99.0,
            salePrice = 20.0
        )

        assertTrue(result.isFailure)
        assertTrue(calls.isEmpty())
        coVerify(exactly = 0) { productRepository.update(any()) }
        coVerify(exactly = 0) { movementRepository.insert(any()) }
    }
}
