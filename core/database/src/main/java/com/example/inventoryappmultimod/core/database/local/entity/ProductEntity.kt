package com.example.inventoryappmultimod.core.database.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "products",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = BusinessEntity::class,
            parentColumns = ["id"],
            childColumns = ["businessId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["barcode"]),
        Index(value = ["categoryId"])
    ]
)
data class ProductEntity(
    @PrimaryKey
    val id: String,
    val businessId: String,
    val name: String,
    val description: String?,
    val barcode: String?,
    val categoryId: String?,
    val salePrice: Double,
    val weightedAverageCost: Double,
    val currentStock: Double,
    val minStockAlert: Double,
    val photoUri: String?,
    val photoCropX: Float? = null,
    val photoCropY: Float? = null,
    val photoCropScale: Float? = null,
    val createdAt: Long,
    val updatedAt: Long,
    val remoteId: String?,
    val syncedAt: Long?,
    val pendingSync: Boolean = false
)
