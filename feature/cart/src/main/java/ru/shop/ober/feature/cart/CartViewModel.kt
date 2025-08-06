package ru.shop.ober.feature.cart

import dagger.hilt.android.lifecycle.HiltViewModel
import ru.shop.ober.core.ui.base.BaseViewModel
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor() : BaseViewModel<CartState, CartEvent>() {
    
    override fun createInitialState(): CartState {
        return CartState()
    }
    
    override fun onEvent(event: CartEvent) {
        when (event) {
            // TODO: Обработка событий корзины
        }
    }
}

data class CartState(
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class CartEvent {
    // TODO: События корзины
} 