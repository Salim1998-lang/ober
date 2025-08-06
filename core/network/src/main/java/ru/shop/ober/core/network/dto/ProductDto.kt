package ru.shop.ober.core.network.dto

import com.google.gson.annotations.SerializedName

data class ProductDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("price")
    val price: Double,
    @SerializedName("original_price")
    val originalPrice: Double?,
    @SerializedName("image_url")
    val imageUrl: String,
    @SerializedName("category")
    val category: String,
    @SerializedName("is_available")
    val isAvailable: Boolean,
    @SerializedName("rating")
    val rating: Float = 0f,
    @SerializedName("review_count")
    val reviewCount: Int = 0,
    @SerializedName("discount")
    val discount: Int = 0
) 