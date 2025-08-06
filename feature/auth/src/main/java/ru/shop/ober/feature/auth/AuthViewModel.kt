package ru.shop.ober.feature.auth

import dagger.hilt.android.lifecycle.HiltViewModel
import ru.shop.ober.core.ui.base.BaseViewModel
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor() : BaseViewModel<AuthState, AuthEvent>() {
    
    override fun createInitialState(): AuthState {
        return AuthState()
    }
    
    override fun onEvent(event: AuthEvent) {
        when (event) {
            // TODO: Обработка событий авторизации
        }
    }
}

data class AuthState(
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class AuthEvent {
    // TODO: События авторизации
} 