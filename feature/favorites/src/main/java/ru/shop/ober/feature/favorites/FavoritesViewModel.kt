package ru.shop.ober.feature.favorites

import dagger.hilt.android.lifecycle.HiltViewModel
import ru.shop.ober.core.ui.base.BaseViewModel
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor() : BaseViewModel<FavoritesState, FavoritesEvent>() {
    
    override fun createInitialState(): FavoritesState {
        return FavoritesState()
    }
    
    override fun onEvent(event: FavoritesEvent) {
        when (event) {
            // TODO: Обработка событий избранного
        }
    }
}

data class FavoritesState(
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class FavoritesEvent {
    // TODO: События избранного
} 