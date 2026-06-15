package com.example.inventoryappmultimod.feature.product.domain.usecase

import com.example.inventoryappmultimod.core.common.BusinessId
import com.example.inventoryappmultimod.core.common.ProductId
import com.example.inventoryappmultimod.feature.product.domain.model.Product
import com.example.inventoryappmultimod.feature.product.domain.model.SaveProductRequest
import com.example.inventoryappmultimod.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.util.UUID
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    operator fun invoke(businessId: BusinessId): Flow<List<Product>> =
        productRepository.getByBusinessId(businessId)
}

class GetProductByIdUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    operator fun invoke(productId: ProductId): Flow<Product?> =
        productRepository.getById(productId)
}

class GetProductByBarcodeUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke(businessId: BusinessId, barcode: String): Product? =
        productRepository.getByBarcode(businessId, barcode)
}

class SearchProductsUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    operator fun invoke(businessId: BusinessId, query: String): Flow<List<Product>> =
        productRepository.search(businessId, query)
}

class GetLowStockProductsUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    operator fun invoke(businessId: BusinessId): Flow<List<Product>> =
        productRepository.getLowStock(businessId)
}

class DeleteProductUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke(productId: ProductId) {
        productRepository.deleteById(productId)
    }
}

class SaveProductUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke(request: SaveProductRequest) {
        val now = System.currentTimeMillis()
        if (request.id != null) {
            val existing = productRepository.getById(request.id).first()
            if (existing != null) {
                val updated = existing.copy(
                    name = request.name,
                    description = request.description,
                    barcode = request.barcode,
                    category = request.category,
                    salePrice = request.salePrice,
                    minStockAlert = request.minStockAlert,
                    photoUri = request.photoUri,
                    photoCropX = request.photoCropX,
                    photoCropY = request.photoCropY,
                    photoCropScale = request.photoCropScale,
                    updatedAt = now
                )
                productRepository.update(updated)
            }
        } else {
            val product = Product(
                id = ProductId(UUID.randomUUID().toString()),
                businessId = request.businessId,
                name = request.name,
                description = request.description,
                barcode = request.barcode,
                category = request.category,
                salePrice = request.salePrice,
                weightedAverageCost = 0.0,
                currentStock = 0.0,
                minStockAlert = request.minStockAlert,
                photoUri = request.photoUri,
                photoCropX = request.photoCropX,
                photoCropY = request.photoCropY,
                photoCropScale = request.photoCropScale,
                createdAt = now,
                updatedAt = now
            )
            productRepository.insert(product)
        }
    }
}
