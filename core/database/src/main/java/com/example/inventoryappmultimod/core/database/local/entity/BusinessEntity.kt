package com.example.inventoryappmultimod.core.database.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "businesses")
data class BusinessEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String?,
    val currencySymbol: String = "$",
    val createdAt: Long,
    val remoteId: String?,
    val syncedAt: Long?,
    val pendingSync: Boolean = false
)
