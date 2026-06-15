package com.example.inventoryappmultimod.feature.category.data.di

import com.example.inventoryappmultimod.feature.category.data.repository.CategoryRepositoryImpl
import com.example.inventoryappmultimod.feature.category.domain.repository.CategoryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class CategoryModule {

    @Binds
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository
}
