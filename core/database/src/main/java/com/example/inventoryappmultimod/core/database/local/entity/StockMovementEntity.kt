package com.example.inventoryappmultimod.core.database.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "stock_movements",
    foreignKeys = [
        ForeignKey(
            entity = ProductEntity::class,
            parentColumns = ["id"],
            childColumns = ["productId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["productId"]),
        Index(value = ["date"])
    ]
)
data class StockMovementEntity(
    @PrimaryKey
    val id: String,
    val businessId: String,
    val productId: String,
    val type: String,
    val quantity: Double,
    val unitCostAtMoment: Double,
    val unitSalePriceAtMoment: Double,
    val totalProfit: Double,
    val date: Long,
    val note: String?,
    val createdAt: Long,
    val remoteId: String?,
    val syncedAt: Long?,
    val pendingSync: Boolean = false
)
