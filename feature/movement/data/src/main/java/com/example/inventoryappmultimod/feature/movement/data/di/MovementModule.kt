package com.example.inventoryappmultimod.feature.movement.data.di

import com.example.inventoryappmultimod.feature.movement.data.repository.StockMovementRepositoryImpl
import com.example.inventoryappmultimod.feature.movement.domain.repository.StockMovementRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class MovementModule {

    @Binds
    abstract fun bindStockMovementRepository(impl: StockMovementRepositoryImpl): StockMovementRepository
}
