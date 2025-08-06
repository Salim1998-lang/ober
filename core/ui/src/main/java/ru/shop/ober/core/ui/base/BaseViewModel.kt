package ru.shop.ober.core.ui.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.shop.ober.core.common.Result

abstract class BaseViewModel<State, Event> : ViewModel() {
    
    private val _state = MutableStateFlow(createInitialState())
    val state: StateFlow<State> = _state.asStateFlow()
    
    abstract fun createInitialState(): State
    
    protected fun setState(reduce: State.() -> State) {
        val newState = state.value.reduce()
        _state.value = newState
    }
    
    abstract fun onEvent(event: Event)
    
    protected fun launch(block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                block()
            } catch (e: Exception) {
                handleError(e)
            }
        }
    }
    
    protected open fun handleError(exception: Exception) {
        // Override in child classes to handle specific errors
    }
    
    protected fun <T> handleResult(result: Result<T>, onSuccess: (T) -> Unit) {
        when (result) {
            is Result.Success -> onSuccess(result.data)
            is Result.Error -> handleError(result.exception)
            is Result.Loading -> {
                // Handle loading state if needed
            }
        }
    }
} 