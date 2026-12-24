package com.example.inventoryappmultimod.core.common.transaction

interface TransactionRunner {
    suspend fun <T> runInTransaction(block: suspend () -> T): T
}
