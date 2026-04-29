package com.app.mshekari.ui.screens.catalog

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.app.mshekari.data.repository.Product
import com.app.mshekari.data.repository.NVDWProductRepository
import com.app.mshekari.navigation.NVDW
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NVDWViewModel(
        savedStateHandle: SavedStateHandle,
        private val productRepository: NVDWProductRepository
) : ViewModel() {

    private val productId: Int = savedStateHandle.toRoute<NVDW>().productId

    private val _product = MutableStateFlow<Product?>(null)
    val product: StateFlow<Product?> = _product.asStateFlow()

    init {
        loadProduct()
    }

    private fun loadProduct() {
        _product.value = productRepository.getProductById(productId)
    }
}
