package ru.shop.ober.feature.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import ru.shop.ober.core.ui.base.BaseFragment
import ru.shop.ober.feature.home.databinding.FragmentHomeBinding

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>() {
    
    private val viewModel: HomeViewModel by viewModels()
    
    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentHomeBinding {
        return FragmentHomeBinding.inflate(inflater, container, false)
    }
    
    override fun setupViews() {
        // Настройка UI элементов
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.onEvent(HomeEvent.Refresh)
        }
        
        // Обработчики кликов
        binding.btnCatalog.setOnClickListener {
            viewModel.onEvent(HomeEvent.NavigateToCatalog)
        }
        
        binding.btnGarden.setOnClickListener {
            viewModel.onEvent(HomeEvent.NavigateToGarden)
        }
    }
    
    override fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                updateUI(state)
            }
        }
    }
    
    private fun updateUI(state: HomeState) {
        binding.swipeRefresh.isRefreshing = state.isLoading
        
        // Обновление популярных категорий
        // TODO: Добавить адаптер для RecyclerView
        
        // Обновление баннеров
        // TODO: Добавить ViewPager для баннеров
        
        // Обработка ошибок
        state.error?.let { error ->
            // Показать ошибку пользователю
        }
    }
} 