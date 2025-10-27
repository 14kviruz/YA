package com.example.ya.data.model

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("price")
    val price: Double,
    
    @SerializedName("category_id")
    val categoryId: String,
    
    @SerializedName("image_url")
    val imageUrl: String,
    
    @SerializedName("stock")
    val stock: Int,
    
    @SerializedName("is_active")
    val isActive: Boolean = true,
    
    @SerializedName("created_at")
    val createdAt: String,
    
    @SerializedName("updated_at")
    val updatedAt: String? = null
)

data class ProductRequest(
    @SerializedName("name")
    val name: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("price")
    val price: Double,
    
    @SerializedName("category_id")
    val categoryId: String,
    
    @SerializedName("image_url")
    val imageUrl: String,
    
    @SerializedName("stock")
    val stock: Int
)

data class ProductsResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("message")
    val message: String,
    
    @SerializedName("products")
    val products: List<Product>? = null,
    
    @SerializedName("total")
    val total: Int? = null
)
