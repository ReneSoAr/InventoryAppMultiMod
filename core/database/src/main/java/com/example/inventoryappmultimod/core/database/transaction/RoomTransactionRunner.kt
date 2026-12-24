package com.example.inventoryappmultimod.core.database.transaction

import androidx.room.withTransaction
import com.example.inventoryappmultimod.core.common.transaction.TransactionRunner
import com.example.inventoryappmultimod.core.database.local.AppDatabase
import javax.inject.Inject

class RoomTransactionRunner @Inject constructor(
    private val database: AppDatabase
) : TransactionRunner {

    override suspend fun <T> runInTransaction(block: suspend () -> T): T =
        database.withTransaction(block)
}
