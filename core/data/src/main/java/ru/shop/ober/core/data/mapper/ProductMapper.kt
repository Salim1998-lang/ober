package ru.shop.ober.core.data.mapper

import ru.shop.ober.core.database.entity.ProductEntity
import ru.shop.ober.core.domain.model.Product
import ru.shop.ober.core.network.dto.ProductDto

fun ProductDto.toEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        name = name,
        description = description,
        price = price,
        originalPrice = originalPrice,
        imageUrl = imageUrl,
        category = category,
        isAvailable = isAvailable,
        rating = rating,
        reviewCount = reviewCount,
        discount = discount
    )
}

fun ProductEntity.toDomain(): Product {
    return Product(
        id = id,
        name = name,
        description = description,
        price = price,
        originalPrice = originalPrice,
        imageUrl = imageUrl,
        category = category,
        isAvailable = isAvailable,
        isFavorite = isFavorite,
        rating = rating,
        reviewCount = reviewCount,
        discount = discount
    )
}

fun Product.toEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        name = name,
        description = description,
        price = price,
        originalPrice = originalPrice,
        imageUrl = imageUrl,
        category = category,
        isAvailable = isAvailable,
        isFavorite = isFavorite,
        rating = rating,
        reviewCount = reviewCount,
        discount = discount
    )
} 