package com.example.inventoryappmultimod.core.database.local.entity

import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "categories",
    indices = [Index(value = ["businessId"])]
)
data class CategoryEntity(
    @androidx.room.PrimaryKey
    val id: String,
    val businessId: String,
    val name: String,
    val createdAt: Long,
    val remoteId: String?,
    val syncedAt: Long?,
    val pendingSync: Boolean = false
)
