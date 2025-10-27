package com.example.ya.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ya.data.model.Category
import com.example.ya.data.model.Product
import com.example.ya.data.model.ProductRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()
    
    fun loadCategories() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simular delay de red
                kotlinx.coroutines.delay(1000)
                
                // Categorías de computadoras y piezas
                val categories = listOf(
                    Category("1", "Procesadores", "CPUs Intel y AMD", "https://example.com/cpu.jpg", true, System.currentTimeMillis().toString()),
                    Category("2", "Tarjetas Gráficas", "GPUs NVIDIA y AMD", "https://example.com/gpu.jpg", true, System.currentTimeMillis().toString()),
                    Category("3", "Memoria RAM", "Memoria DDR4 y DDR5", "https://example.com/ram.jpg", true, System.currentTimeMillis().toString()),
                    Category("4", "Almacenamiento", "SSDs y HDDs", "https://example.com/storage.jpg", true, System.currentTimeMillis().toString()),
                    Category("5", "Placas Base", "Motherboards Intel y AMD", "https://example.com/motherboard.jpg", true, System.currentTimeMillis().toString()),
                    Category("6", "Fuentes de Poder", "PSUs de alta eficiencia", "https://example.com/psu.jpg", true, System.currentTimeMillis().toString()),
                    Category("7", "Gabinetes", "Cases para PC gaming", "https://example.com/case.jpg", true, System.currentTimeMillis().toString()),
                    Category("8", "Refrigeración", "Coolers y AIOs", "https://example.com/cooling.jpg", true, System.currentTimeMillis().toString()),
                    Category("9", "Periféricos", "Teclados, ratones y monitores", "https://example.com/peripherals.jpg", true, System.currentTimeMillis().toString()),
                    Category("10", "Laptops", "Laptops gaming y profesionales", "https://example.com/laptops.jpg", true, System.currentTimeMillis().toString())
                )
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    categories = categories
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error al cargar categorías"
                )
            }
        }
    }
    
    fun loadProducts(categoryId: String? = null, search: String? = null) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simular delay de red
                kotlinx.coroutines.delay(1000)
                
                // Productos de computadoras y piezas
                val products = listOf(
                    Product("1", "Intel Core i9-13900K", "Procesador Intel de 24 núcleos", 599.99, "1", "https://example.com/i9.jpg", 8, true, System.currentTimeMillis().toString()),
                    Product("2", "NVIDIA RTX 4080", "Tarjeta gráfica gaming de alta gama", 1199.99, "2", "https://example.com/rtx4080.jpg", 5, true, System.currentTimeMillis().toString()),
                    Product("3", "Corsair Vengeance 32GB", "Kit de memoria DDR5-5600", 199.99, "3", "https://example.com/ram32gb.jpg", 12, true, System.currentTimeMillis().toString()),
                    Product("4", "Samsung 980 PRO 2TB", "SSD NVMe de alta velocidad", 249.99, "4", "https://example.com/ssd2tb.jpg", 15, true, System.currentTimeMillis().toString()),
                    Product("5", "ASUS ROG Strix Z790", "Placa base Intel Z790", 399.99, "5", "https://example.com/motherboard.jpg", 6, true, System.currentTimeMillis().toString()),
                    Product("6", "Corsair RM850x", "Fuente de poder 850W 80+ Gold", 149.99, "6", "https://example.com/psu850w.jpg", 10, true, System.currentTimeMillis().toString()),
                    Product("7", "Fractal Design Meshify C", "Gabinete ATX con ventilación", 89.99, "7", "https://example.com/case.jpg", 8, true, System.currentTimeMillis().toString()),
                    Product("8", "Corsair H150i Elite", "AIO 360mm RGB", 179.99, "8", "https://example.com/aio360.jpg", 7, true, System.currentTimeMillis().toString()),
                    Product("9", "Logitech G Pro X", "Teclado mecánico gaming", 129.99, "9", "https://example.com/keyboard.jpg", 20, true, System.currentTimeMillis().toString()),
                    Product("10", "ASUS ROG Strix G15", "Laptop gaming RTX 4060", 1299.99, "10", "https://example.com/laptop.jpg", 4, true, System.currentTimeMillis().toString())
                )
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    products = products
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error al cargar productos"
                )
            }
        }
    }
    
    fun loadProduct(id: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simular delay de red
                kotlinx.coroutines.delay(500)
                
                // Buscar producto en la lista actual
                val product = _uiState.value.products.find { it.id == id }
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    selectedProduct = product
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error al cargar producto"
                )
            }
        }
    }
    
    fun createProduct(token: String, product: ProductRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simular delay de red
                kotlinx.coroutines.delay(1000)
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Producto creado exitosamente"
                )
                // Recargar productos
                loadProducts()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error al crear producto"
                )
            }
        }
    }
    
    fun updateProduct(token: String, id: String, product: ProductRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simular delay de red
                kotlinx.coroutines.delay(1000)
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Producto actualizado exitosamente"
                )
                // Recargar productos
                loadProducts()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error al actualizar producto"
                )
            }
        }
    }
    
    fun deleteProduct(token: String, id: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simular delay de red
                kotlinx.coroutines.delay(1000)
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Producto eliminado exitosamente"
                )
                // Recargar productos
                loadProducts()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error al eliminar producto"
                )
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null, successMessage = null)
    }
}

data class ProductUiState(
    val isLoading: Boolean = false,
    val categories: List<Category> = emptyList(),
    val products: List<Product> = emptyList(),
    val selectedProduct: Product? = null,
    val error: String? = null,
    val successMessage: String? = null
)
