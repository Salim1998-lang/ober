package ru.shop.ober.feature.catalog

import dagger.hilt.android.lifecycle.HiltViewModel
import ru.shop.ober.core.ui.base.BaseViewModel
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor() : BaseViewModel<CatalogState, CatalogEvent>() {
    
    override fun createInitialState(): CatalogState {
        return CatalogState()
    }
    
    override fun onEvent(event: CatalogEvent) {
        when (event) {
            // TODO: Обработка событий каталога
        }
    }
}

data class CatalogState(
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class CatalogEvent {
    // TODO: События каталога
} 