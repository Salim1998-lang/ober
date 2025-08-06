package ru.shop.ober.core.domain.model

data class CartItem(
    val id: String,
    val product: Product,
    val quantity: Int
) {
    val totalPrice: Double
        get() = product.price * quantity
} 