package com.example.inventoryappmultimod.feature.reports.data.di

import com.example.inventoryappmultimod.feature.reports.data.repository.ReportRepositoryImpl
import com.example.inventoryappmultimod.feature.reports.domain.repository.ReportRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ReportsDataModule {

    @Binds
    @Singleton
    abstract fun bindReportRepository(impl: ReportRepositoryImpl): ReportRepository
}
