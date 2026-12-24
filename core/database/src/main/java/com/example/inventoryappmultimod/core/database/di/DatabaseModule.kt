package com.example.inventoryappmultimod.core.database.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.inventoryappmultimod.core.database.local.AppDatabase
import com.example.inventoryappmultimod.core.database.transaction.RoomTransactionRunner
import com.example.inventoryappmultimod.core.common.transaction.TransactionRunner
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "inventory_database.db"
        )
            .fallbackToDestructiveMigration()
            .addCallback(object : RoomDatabase.Callback() {
                override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)
                    db.execSQL(
                        """
                        INSERT INTO businesses (id, name, description, currencySymbol, createdAt, remoteId, syncedAt, pendingSync)
                        VALUES ('business-default', 'Mi Negocio', NULL, '$', ?, NULL, NULL, 0)
                        """.trimIndent(),
                        arrayOf(System.currentTimeMillis())
                    )
                }
            })
            .build()
    }

    @Provides
    fun provideBusinessDao(database: AppDatabase) = database.businessDao()

    @Provides
    fun provideCategoryDao(database: AppDatabase) = database.categoryDao()

    @Provides
    fun provideProductDao(database: AppDatabase) = database.productDao()

    @Provides
    fun provideStockMovementDao(database: AppDatabase) = database.stockMovementDao()

    @Provides
    fun provideSyncQueueDao(database: AppDatabase) = database.syncQueueDao()

    @Provides
    fun provideTransactionRunner(database: AppDatabase): TransactionRunner =
        RoomTransactionRunner(database)
}
