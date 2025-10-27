package com.example.ya.data.repository

import com.example.ya.data.api.ApiClient
import com.example.ya.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AuthRepository {
    
    private val apiService = ApiClient.apiService
    
    suspend fun login(email: String, password: String): Flow<Result<AuthResponse>> = flow {
        try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error de autenticación")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun register(email: String, password: String, name: String, phone: String? = null): Flow<Result<AuthResponse>> = flow {
        try {
            val response = apiService.register(RegisterRequest(email, password, name, phone))
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error en el registro")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun getProfile(token: String): Flow<Result<User>> = flow {
        try {
            val response = apiService.getProfile("Bearer $token")
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al obtener perfil")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun updateProfile(token: String, user: User): Flow<Result<User>> = flow {
        try {
            val response = apiService.updateProfile("Bearer $token", user)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al actualizar perfil")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
