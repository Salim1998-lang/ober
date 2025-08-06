package ru.shop.ober.core.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.shop.ober.core.common.Result
import ru.shop.ober.core.domain.model.Product
import ru.shop.ober.core.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<Result<List<Product>>> {
        return repository.getProducts()
    }
} 