package com.example.inventoryappmultimod.feature.product.ui.form

import androidx.lifecycle.SavedStateHandle
import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.CategoryId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.category.domain.model.Category
import com.example.inventoryappmultimod.feature.category.domain.usecase.GetCategoriesUseCase
import com.example.inventoryappmultimod.feature.category.domain.usecase.SaveCategoryUseCase
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.usecase.GetProductByIdUseCase
import com.example.inventoryappmultimod.feature.product.domain.usecase.SaveProductUseCase
import com.example.inventoryappmultimod.feature.product.ui.MainDispatcherRule
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProductFormViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val businessId = BusinessId("business-default")

    private val getProductByIdUseCase = mockk<GetProductByIdUseCase>()
    private val saveProductUseCase = mockk<SaveProductUseCase>()
    private val getCategoriesUseCase = mockk<GetCategoriesUseCase>()
    private val saveCategoryUseCase = mockk<SaveCategoryUseCase>()

    @After
    fun tearDown() {
        clearAllMocks()
    }

    private fun createViewModel(savedState: Map<String, Any?> = emptyMap()) = ProductFormViewModel(
        savedStateHandle = SavedStateHandle(savedState),
        getProductByIdUseCase = getProductByIdUseCase,
        saveProductUseCase = saveProductUseCase,
        getCategoriesUseCase = getCategoriesUseCase,
        saveCategoryUseCase = saveCategoryUseCase
    )

    private fun category(id: String = "cat-1", name: String = "Alimentos") = Category(
        id = CategoryId(id),
        businessId = businessId,
        name = name
    )

    private fun product(
        id: String = "product-1",
        category: Category? = null
    ) = Product(
        id = ProductId(id),
        businessId = businessId,
        name = "Arroz",
        description = "Arroz integral",
        barcode = "123456",
        category = category,
        salePrice = 20.0,
        weightedAverageCost = 10.0,
        currentStock = 5.0,
        minStockAlert = 1.0,
        photoUri = null,
        createdAt = 0L,
        updatedAt = 0L
    )

    @Test
    fun `categories emitted before product in edit mode are kept`() = runTest(mainDispatcherRule.testDispatcher) {
        val categories = listOf(category(id = "cat-1"), category(id = "cat-2", name = "Bebidas"))
        val selectedCategory = categories.first()
        val product = product(category = selectedCategory)
        every { getCategoriesUseCase(businessId) } returns flowOf(categories)
        every { getProductByIdUseCase(ProductId("product-1")) } returns flowOf(product)

        val viewModel = createViewModel(mapOf("productId" to "product-1"))
        advanceUntilIdle()

        val state = viewModel.uiState.value as ProductFormUiState.Form
        assertEquals("Arroz", state.name)
        assertEquals(selectedCategory, state.selectedCategory)
        assertEquals(categories, state.categories)
        assertEquals(true, state.isEditMode)
    }

    @Test
    fun `categories emitted after product in edit mode still populate`() = runTest(mainDispatcherRule.testDispatcher) {
        val categoriesFlow = MutableSharedFlow<List<Category>>()
        val categories = listOf(category(id = "cat-1"))
        val product = product()
        every { getCategoriesUseCase(businessId) } returns categoriesFlow
        every { getProductByIdUseCase(ProductId("product-1")) } returns flowOf(product)

        val viewModel = createViewModel(mapOf("productId" to "product-1"))
        advanceUntilIdle()

        categoriesFlow.emit(categories)
        advanceUntilIdle()

        val state = viewModel.uiState.value as ProductFormUiState.Form
        assertEquals(categories, state.categories)
        assertEquals("Arroz", state.name)
    }

    @Test
    fun `new product form loads categories on create`() = runTest(mainDispatcherRule.testDispatcher) {
        val categories = listOf(category(id = "cat-1"))
        every { getCategoriesUseCase(businessId) } returns flowOf(categories)

        val viewModel = createViewModel()
        advanceUntilIdle()

        val state = viewModel.uiState.value as ProductFormUiState.Form
        assertEquals(categories, state.categories)
        assertNull(state.selectedCategory)
        assertEquals(false, state.isEditMode)
    }
}
