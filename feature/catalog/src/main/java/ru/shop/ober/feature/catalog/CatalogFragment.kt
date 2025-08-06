package ru.shop.ober.feature.catalog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import ru.shop.ober.core.ui.base.BaseFragment
import ru.shop.ober.feature.catalog.databinding.FragmentCatalogBinding

@AndroidEntryPoint
class CatalogFragment : BaseFragment<FragmentCatalogBinding>() {
    
    private val viewModel: CatalogViewModel by viewModels()
    
    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentCatalogBinding {
        return FragmentCatalogBinding.inflate(inflater, container, false)
    }
    
    override fun setupViews() {
        // TODO: Настройка UI элементов каталога
    }
    
    override fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                // TODO: Обновление UI
            }
        }
    }
} 