package ru.shop.ober.core.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.shop.ober.core.common.Result
import ru.shop.ober.core.domain.model.Category
import ru.shop.ober.core.domain.repository.ProductRepository
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<Result<List<Category>>> {
        return repository.getCategories()
    }
}

class GetPopularCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<Result<List<Category>>> {
        return repository.getPopularCategories()
    }
} 