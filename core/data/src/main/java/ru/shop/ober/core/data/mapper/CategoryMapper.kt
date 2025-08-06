package ru.shop.ober.core.data.mapper

import ru.shop.ober.core.domain.model.Category
import ru.shop.ober.core.network.dto.CategoryDto

fun CategoryDto.toDomain(): Category {
    return Category(
        id = id,
        name = name,
        description = description,
        imageUrl = imageUrl,
        productCount = productCount,
        isPopular = isPopular
    )
} 