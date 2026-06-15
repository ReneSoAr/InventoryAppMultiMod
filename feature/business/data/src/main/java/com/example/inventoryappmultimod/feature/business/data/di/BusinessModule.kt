package com.example.inventoryappmultimod.feature.business.data.di

import com.example.inventoryappmultimod.feature.business.data.repository.BusinessRepositoryImpl
import com.example.inventoryappmultimod.feature.business.domain.repository.BusinessRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class BusinessModule {

    @Binds
    abstract fun bindBusinessRepository(impl: BusinessRepositoryImpl): BusinessRepository
}
