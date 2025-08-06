package ru.shop.ober.core.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import ru.shop.ober.core.common.Result
import ru.shop.ober.core.data.mapper.toDomain
import ru.shop.ober.core.data.mapper.toEntity
import ru.shop.ober.core.database.dao.ProductDao
import ru.shop.ober.core.domain.model.Category
import ru.shop.ober.core.domain.model.Product
import ru.shop.ober.core.domain.repository.ProductRepository
import ru.shop.ober.core.network.api.ProductApi
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi,
    private val productDao: ProductDao
) : ProductRepository {

    override fun getProducts(): Flow<Result<List<Product>>> = flow {
        emit(Result.Loading)
        try {
            // Сначала получаем из базы данных
            val cachedProducts = productDao.getAllProducts().map { entities ->
                entities.map { it.toDomain() }
            }
            
            // Затем обновляем из сети
            val networkProducts = api.getProducts()
            val productEntities = networkProducts.map { it.toEntity() }
            productDao.insertProducts(productEntities)
            
            emit(Result.Success(productEntities.map { it.toDomain() }))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override fun getProductsByCategory(categoryId: String): Flow<Result<List<Product>>> = flow {
        emit(Result.Loading)
        try {
            val products = productDao.getProductsByCategory(categoryId).map { entities ->
                entities.map { it.toDomain() }
            }
            emit(Result.Success(products.first()))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override fun getProductById(id: String): Flow<Result<Product>> = flow {
        emit(Result.Loading)
        try {
            val product = productDao.getProductById(id)?.toDomain()
            if (product != null) {
                emit(Result.Success(product))
            } else {
                emit(Result.Error(Exception("Product not found")))
            }
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override fun searchProducts(query: String): Flow<Result<List<Product>>> = flow {
        emit(Result.Loading)
        try {
            val products = productDao.searchProducts(query).map { entities ->
                entities.map { it.toDomain() }
            }
            emit(Result.Success(products.first()))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override fun getCategories(): Flow<Result<List<Category>>> = flow {
        emit(Result.Loading)
        try {
            val categories = api.getCategories().map { it.toDomain() }
            emit(Result.Success(categories))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override fun getPopularCategories(): Flow<Result<List<Category>>> = flow {
        emit(Result.Loading)
        try {
            val categories = api.getPopularCategories().map { it.toDomain() }
            emit(Result.Success(categories))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override suspend fun toggleFavorite(productId: String): Result<Boolean> {
        return try {
            val product = productDao.getProductById(productId)
            if (product != null) {
                val newFavoriteStatus = !product.isFavorite
                productDao.updateFavoriteStatus(productId, newFavoriteStatus)
                Result.Success(newFavoriteStatus)
            } else {
                Result.Error(Exception("Product not found"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override fun getFavoriteProducts(): Flow<Result<List<Product>>> = flow {
        emit(Result.Loading)
        try {
            val products = productDao.getFavoriteProducts().map { entities ->
                entities.map { it.toDomain() }
            }
            emit(Result.Success(products.first()))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }
} 