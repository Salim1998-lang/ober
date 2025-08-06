package ru.shop.ober.core.network.dto

import com.google.gson.annotations.SerializedName

data class CategoryDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("description")
    val description: String?,
    @SerializedName("image_url")
    val imageUrl: String,
    @SerializedName("product_count")
    val productCount: Int = 0,
    @SerializedName("is_popular")
    val isPopular: Boolean = false
) 