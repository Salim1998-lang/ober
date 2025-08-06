package ru.shop.ober.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double?,
    val imageUrl: String,
    val category: String,
    val isAvailable: Boolean,
    val isFavorite: Boolean = false,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val discount: Int = 0
) 