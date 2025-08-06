package ru.shop.ober.core.network.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import ru.shop.ober.core.network.dto.ProductDto
import ru.shop.ober.core.network.dto.CategoryDto

interface ProductApi {
    @GET("products")
    suspend fun getProducts(): List<ProductDto>
    
    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: String): ProductDto
    
    @GET("products")
    suspend fun searchProducts(@Query("q") query: String): List<ProductDto>
    
    @GET("categories")
    suspend fun getCategories(): List<CategoryDto>
    
    @GET("categories/popular")
    suspend fun getPopularCategories(): List<CategoryDto>
} 