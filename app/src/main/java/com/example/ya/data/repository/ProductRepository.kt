package com.example.ya.data.repository

import com.example.ya.data.api.ApiClient
import com.example.ya.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ProductRepository {
    
    private val apiService = ApiClient.apiService
    
    suspend fun getCategories(): Flow<Result<List<Category>>> = flow {
        try {
            val response = apiService.getCategories()
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.categories ?: emptyList()))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al obtener categorías")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun getProducts(categoryId: String? = null, search: String? = null): Flow<Result<List<Product>>> = flow {
        try {
            val response = apiService.getProducts(categoryId, search)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.products ?: emptyList()))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al obtener productos")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun getProduct(id: String): Flow<Result<Product>> = flow {
        try {
            val response = apiService.getProduct(id)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al obtener producto")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun createProduct(token: String, product: ProductRequest): Flow<Result<Product>> = flow {
        try {
            val response = apiService.createProduct("Bearer $token", product)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al crear producto")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun updateProduct(token: String, id: String, product: ProductRequest): Flow<Result<Product>> = flow {
        try {
            val response = apiService.updateProduct("Bearer $token", id, product)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al actualizar producto")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun deleteProduct(token: String, id: String): Flow<Result<Unit>> = flow {
        try {
            val response = apiService.deleteProduct("Bearer $token", id)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(Unit))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al eliminar producto")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
