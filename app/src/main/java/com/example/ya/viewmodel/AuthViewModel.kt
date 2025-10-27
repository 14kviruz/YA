package com.example.ya.viewmodel

import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ya.data.model.AuthResponse
import com.example.ya.data.model.User
import com.example.ya.data.model.UserRole
import com.example.ya.data.repository.AuthRepository
import com.example.ya.utils.GoogleAuthHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    
    private val authRepository = AuthRepository()
    
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simulación de login local para pruebas
                if (email.isBlank() || password.isBlank()) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Email y contraseña son obligatorios"
                    )
                    return@launch
                }
                
                // Simular delay de red
                kotlinx.coroutines.delay(1000)
                
                // Crear usuario local (en una app real, esto vendría del servidor)
                val user = User(
                    id = "user_${System.currentTimeMillis()}",
                    name = "Usuario Demo",
                    email = email,
                    phone = null,
                    role = UserRole.CLIENT,
                    address = null,
                    createdAt = System.currentTimeMillis().toString(),
                    isActive = true
                )
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isLoggedIn = true,
                    user = user
                )
                _currentUser.value = user
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error en el login"
                )
            }
        }
    }
    
    fun register(email: String, password: String, name: String, phone: String? = null) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Simulación de registro local para pruebas
                if (email.isBlank() || password.isBlank() || name.isBlank()) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Todos los campos son obligatorios"
                    )
                    return@launch
                }
                
                if (password.length < 6) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "La contraseña debe tener al menos 6 caracteres"
                    )
                    return@launch
                }
                
                // Simular delay de red
                kotlinx.coroutines.delay(1000)
                
                // Crear usuario local
                val newUser = User(
                    id = "user_${System.currentTimeMillis()}",
                    name = name,
                    email = email,
                    phone = phone,
                    role = UserRole.CLIENT,
                    address = null,
                    createdAt = System.currentTimeMillis().toString(),
                    isActive = true
                )
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isLoggedIn = true,
                    user = newUser
                )
                _currentUser.value = newUser
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error en el registro"
                )
            }
        }
    }
    
    fun logout() {
        _uiState.value = AuthUiState()
        _currentUser.value = null
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    fun signInWithGoogle(context: Context, intent: Intent) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val googleAuthHelper = GoogleAuthHelper(context)
                val result = googleAuthHelper.signInWithGoogle(intent)
                
                result.fold(
                    onSuccess = { userId ->
                        // Crear un usuario temporal con Google
                        val googleUser = User(
                            id = userId,
                            name = "Usuario Google",
                            email = "usuario@google.com",
                            phone = null,
                            role = UserRole.CLIENT, // Por defecto como cliente
                            address = null,
                            createdAt = System.currentTimeMillis().toString(),
                            isActive = true
                        )
                        
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            isLoggedIn = true,
                            user = googleUser
                        )
                        _currentUser.value = googleUser
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = exception.message ?: "Error en Google Sign-In"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error desconocido"
                )
            }
        }
    }
    
    fun getGoogleSignInIntent(context: Context): Intent? {
        return try {
            val googleAuthHelper = GoogleAuthHelper(context)
            googleAuthHelper.getSignInIntent()
        } catch (e: Exception) {
            null
        }
    }
}

data class AuthUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
