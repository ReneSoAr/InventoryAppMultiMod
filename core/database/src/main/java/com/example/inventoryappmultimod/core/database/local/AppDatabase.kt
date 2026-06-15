package com.example.inventoryappmultimod.core.database.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao
import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao
import com.example.inventoryappmultimod.core.database.local.dao.SyncQueueDao
import com.example.inventoryappmultimod.core.database.local.entity.BusinessEntity
import com.example.inventoryappmultimod.core.database.local.entity.CategoryEntity
import com.example.inventoryappmultimod.core.database.local.entity.ProductEntity
import com.example.inventoryappmultimod.core.database.local.entity.StockMovementEntity
import com.example.inventoryappmultimod.core.database.local.entity.SyncQueueEntity

@Database(
    entities = [
        BusinessEntity::class,
        CategoryEntity::class,
        ProductEntity::class,
        StockMovementEntity::class,
        SyncQueueEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun businessDao(): BusinessDao
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao
    abstract fun stockMovementDao(): StockMovementDao
    abstract fun syncQueueDao(): SyncQueueDao
}
