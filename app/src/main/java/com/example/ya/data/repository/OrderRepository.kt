package com.example.ya.data.repository

import com.example.ya.data.api.ApiClient
import com.example.ya.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class OrderRepository {
    
    private val apiService = ApiClient.apiService
    
    suspend fun getOrders(token: String, userId: String? = null): Flow<Result<List<Order>>> = flow {
        try {
            val response = apiService.getOrders("Bearer $token", userId)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.orders ?: emptyList()))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al obtener pedidos")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun getOrder(token: String, id: String): Flow<Result<Order>> = flow {
        try {
            val response = apiService.getOrder("Bearer $token", id)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al obtener pedido")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun createOrder(token: String, order: OrderRequest): Flow<Result<Order>> = flow {
        try {
            val response = apiService.createOrder("Bearer $token", order)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al crear pedido")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
    
    suspend fun updateOrderStatus(token: String, id: String, status: OrderStatus): Flow<Result<Order>> = flow {
        try {
            val response = apiService.updateOrderStatus("Bearer $token", id, mapOf("status" to status.name))
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data!!))
            } else {
                emit(Result.failure(Exception(response.body()?.message ?: "Error al actualizar estado del pedido")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
