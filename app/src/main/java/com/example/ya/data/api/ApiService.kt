package com.example.ya.data.api

import com.example.ya.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // ========== AUTENTICACIÓN ==========
    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): Response<AuthResponse>
    
    @POST("auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest): Response<AuthResponse>
    
    @GET("auth/profile")
    suspend fun getProfile(@Header("Authorization") token: String): Response<ApiResponse<User>>
    
    @PUT("auth/profile")
    suspend fun updateProfile(
        @Header("Authorization") token: String,
        @Body user: User
    ): Response<ApiResponse<User>>
    
    // ========== CATEGORÍAS ==========
    @GET("categories")
    suspend fun getCategories(): Response<CategoriesResponse>
    
    @GET("categories/{id}")
    suspend fun getCategory(@Path("id") id: String): Response<ApiResponse<Category>>
    
    @POST("categories")
    suspend fun createCategory(
        @Header("Authorization") token: String,
        @Body category: CategoryRequest
    ): Response<ApiResponse<Category>>
    
    @PUT("categories/{id}")
    suspend fun updateCategory(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body category: CategoryRequest
    ): Response<ApiResponse<Category>>
    
    @DELETE("categories/{id}")
    suspend fun deleteCategory(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<ApiResponse<Unit>>
    
    // ========== PRODUCTOS ==========
    @GET("products")
    suspend fun getProducts(
        @Query("category_id") categoryId: String? = null,
        @Query("search") search: String? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<ProductsResponse>
    
    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: String): Response<ApiResponse<Product>>
    
    @POST("products")
    suspend fun createProduct(
        @Header("Authorization") token: String,
        @Body product: ProductRequest
    ): Response<ApiResponse<Product>>
    
    @PUT("products/{id}")
    suspend fun updateProduct(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body product: ProductRequest
    ): Response<ApiResponse<Product>>
    
    @DELETE("products/{id}")
    suspend fun deleteProduct(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<ApiResponse<Unit>>
    
    // ========== PEDIDOS ==========
    @GET("orders")
    suspend fun getOrders(
        @Header("Authorization") token: String,
        @Query("user_id") userId: String? = null,
        @Query("status") status: String? = null
    ): Response<OrdersResponse>
    
    @GET("orders/{id}")
    suspend fun getOrder(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<ApiResponse<Order>>
    
    @POST("orders")
    suspend fun createOrder(
        @Header("Authorization") token: String,
        @Body order: OrderRequest
    ): Response<ApiResponse<Order>>
    
    @PUT("orders/{id}/status")
    suspend fun updateOrderStatus(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body status: Map<String, String>
    ): Response<ApiResponse<Order>>
    
    // ========== USUARIOS (ADMIN) ==========
    @GET("admin/users")
    suspend fun getUsers(
        @Header("Authorization") token: String,
        @Query("role") role: String? = null
    ): Response<ApiResponse<List<User>>>
    
    @PUT("admin/users/{id}")
    suspend fun updateUser(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body user: User
    ): Response<ApiResponse<User>>
    
    @DELETE("admin/users/{id}")
    suspend fun deleteUser(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<ApiResponse<Unit>>
    
    // ========== REPORTES (ADMIN) ==========
    @GET("admin/reports/sales")
    suspend fun getSalesReport(
        @Header("Authorization") token: String,
        @Query("start_date") startDate: String? = null,
        @Query("end_date") endDate: String? = null
    ): Response<ApiResponse<Map<String, Any>>>
    
    @GET("admin/reports/products")
    suspend fun getProductsReport(
        @Header("Authorization") token: String
    ): Response<ApiResponse<Map<String, Any>>>
}
