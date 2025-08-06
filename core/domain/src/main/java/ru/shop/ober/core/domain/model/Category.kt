package ru.shop.ober.core.domain.model

data class Category(
    val id: String,
    val name: String,
    val description: String?,
    val imageUrl: String,
    val productCount: Int = 0,
    val isPopular: Boolean = false
) 