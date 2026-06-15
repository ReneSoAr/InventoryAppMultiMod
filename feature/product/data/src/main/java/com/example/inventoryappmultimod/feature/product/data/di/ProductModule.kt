package com.example.inventoryappmultimod.feature.product.data.di

import com.example.inventoryappmultimod.feature.product.data.repository.ProductRepositoryImpl
import com.example.inventoryappmultimod.feature.product.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class ProductModule {

    @Binds
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository
}
