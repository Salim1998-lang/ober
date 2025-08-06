package ru.shop.ober.feature.home

import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.shop.ober.core.domain.model.Category
import ru.shop.ober.core.domain.usecase.GetPopularCategoriesUseCase
import ru.shop.ober.core.ui.base.BaseViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPopularCategoriesUseCase: GetPopularCategoriesUseCase
) : BaseViewModel<HomeState, HomeEvent>() {
    
    override fun createInitialState(): HomeState {
        return HomeState()
    }
    
    init {
        loadData()
    }
    
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.Refresh -> loadData()
            is HomeEvent.NavigateToCatalog -> {
                // TODO: Навигация в каталог
            }
            is HomeEvent.NavigateToGarden -> {
                // TODO: Навигация в садовые товары
            }
        }
    }
    
    private fun loadData() {
        launch {
            setState { copy(isLoading = true, error = null) }
            
            getPopularCategoriesUseCase().collect { result ->
                when (result) {
                    is ru.shop.ober.core.common.Result.Success -> {
                        setState { 
                            copy(
                                isLoading = false,
                                popularCategories = result.data
                            )
                        }
                    }
                    is ru.shop.ober.core.common.Result.Error -> {
                        setState { 
                            copy(
                                isLoading = false,
                                error = result.exception.message
                            )
                        }
                    }
                    is ru.shop.ober.core.common.Result.Loading -> {
                        setState { copy(isLoading = true) }
                    }
                }
            }
        }
    }
}

data class HomeState(
    val isLoading: Boolean = false,
    val popularCategories: List<Category> = emptyList(),
    val error: String? = null
)

sealed class HomeEvent {
    object Refresh : HomeEvent()
    object NavigateToCatalog : HomeEvent()
    object NavigateToGarden : HomeEvent()
} 