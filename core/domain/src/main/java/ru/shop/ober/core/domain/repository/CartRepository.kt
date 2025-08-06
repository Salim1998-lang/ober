package ru.shop.ober.core.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.shop.ober.core.common.Result
import ru.shop.ober.core.domain.model.CartItem

interface CartRepository {
    fun getCartItems(): Flow<Result<List<CartItem>>>
    suspend fun addToCart(productId: String, quantity: Int = 1): Result<Boolean>
    suspend fun removeFromCart(productId: String): Result<Boolean>
    suspend fun updateQuantity(productId: String, quantity: Int): Result<Boolean>
    suspend fun clearCart(): Result<Boolean>
    fun getCartTotal(): Flow<Result<Double>>
    fun getCartItemCount(): Flow<Result<Int>>
} 