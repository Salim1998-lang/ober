package ru.shop.ober.feature.catalog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ru.shop.ober.feature.catalog.databinding.FragmentCatalogBinding

class CartFragment : Fragment() {
    
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = FragmentCatalogBinding.inflate(inflater, container, false).also {
        _binding = it
    }.root
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
} 