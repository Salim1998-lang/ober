package ru.shop.ober.core.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.shop.ober.core.common.Result
import ru.shop.ober.core.domain.model.Product
import ru.shop.ober.core.domain.model.Category

interface ProductRepository {
    fun getProducts(): Flow<Result<List<Product>>>
    fun getProductsByCategory(categoryId: String): Flow<Result<List<Product>>>
    fun getProductById(id: String): Flow<Result<Product>>
    fun searchProducts(query: String): Flow<Result<List<Product>>>
    fun getCategories(): Flow<Result<List<Category>>>
    fun getPopularCategories(): Flow<Result<List<Category>>>
    suspend fun toggleFavorite(productId: String): Result<Boolean>
    fun getFavoriteProducts(): Flow<Result<List<Product>>>
} 