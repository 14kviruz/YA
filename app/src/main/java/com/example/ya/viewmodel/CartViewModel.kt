package com.example.ya.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ya.data.model.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {
    
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()
    
    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()
    
    val totalPrice: Double
        get() = _cartItems.value.sumOf { it.totalPrice }
    
    val totalItems: Int
        get() = _cartItems.value.sumOf { it.quantity }
    
    fun addToCart(productId: String, productName: String, productImage: String, price: Double, quantity: Int = 1) {
        val currentItems = _cartItems.value.toMutableList()
        val existingItemIndex = currentItems.indexOfFirst { it.productId == productId }
        
        if (existingItemIndex != -1) {
            // Si el producto ya existe, actualizar cantidad
            val existingItem = currentItems[existingItemIndex]
            currentItems[existingItemIndex] = existingItem.copy(quantity = existingItem.quantity + quantity)
        } else {
            // Si es un producto nuevo, agregarlo
            currentItems.add(CartItem(productId, productName, productImage, price, quantity))
        }
        
        _cartItems.value = currentItems
    }
    
    fun removeFromCart(productId: String) {
        val currentItems = _cartItems.value.toMutableList()
        currentItems.removeAll { it.productId == productId }
        _cartItems.value = currentItems
    }
    
    fun updateQuantity(productId: String, quantity: Int) {
        if (quantity <= 0) {
            removeFromCart(productId)
            return
        }
        
        val currentItems = _cartItems.value.toMutableList()
        val itemIndex = currentItems.indexOfFirst { it.productId == productId }
        
        if (itemIndex != -1) {
            val item = currentItems[itemIndex]
            currentItems[itemIndex] = item.copy(quantity = quantity)
            _cartItems.value = currentItems
        }
    }
    
    fun clearCart() {
        _cartItems.value = emptyList()
    }
    
    fun createOrder(token: String, shippingAddress: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simular delay de red
                kotlinx.coroutines.delay(2000)
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Pedido creado exitosamente"
                )
                clearCart()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error al crear pedido"
                )
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null, successMessage = null)
    }
}

data class CartUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null
)
