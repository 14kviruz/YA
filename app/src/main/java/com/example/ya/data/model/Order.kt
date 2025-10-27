package com.example.ya.data.model

import com.google.gson.annotations.SerializedName

data class Order(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("user_id")
    val userId: String,
    
    @SerializedName("items")
    val items: List<OrderItem>,
    
    @SerializedName("total")
    val total: Double,
    
    @SerializedName("status")
    val status: OrderStatus,
    
    @SerializedName("shipping_address")
    val shippingAddress: String,
    
    @SerializedName("created_at")
    val createdAt: String,
    
    @SerializedName("updated_at")
    val updatedAt: String? = null
)

data class OrderItem(
    @SerializedName("product_id")
    val productId: String,
    
    @SerializedName("quantity")
    val quantity: Int,
    
    @SerializedName("price")
    val price: Double,
    
    @SerializedName("product_name")
    val productName: String? = null,
    
    @SerializedName("product_image")
    val productImage: String? = null
)

enum class OrderStatus {
    @SerializedName("PENDING")
    PENDING,
    
    @SerializedName("CONFIRMED")
    CONFIRMED,
    
    @SerializedName("SHIPPED")
    SHIPPED,
    
    @SerializedName("DELIVERED")
    DELIVERED,
    
    @SerializedName("CANCELLED")
    CANCELLED
}

data class OrderRequest(
    @SerializedName("items")
    val items: List<OrderItemRequest>,
    
    @SerializedName("shipping_address")
    val shippingAddress: String
)

data class OrderItemRequest(
    @SerializedName("product_id")
    val productId: String,
    
    @SerializedName("quantity")
    val quantity: Int,
    
    @SerializedName("price")
    val price: Double
)

data class OrdersResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("message")
    val message: String,
    
    @SerializedName("orders")
    val orders: List<Order>? = null
)

data class CartItem(
    val productId: String,
    val productName: String,
    val productImage: String,
    val price: Double,
    val quantity: Int
) {
    val totalPrice: Double
        get() = price * quantity
}
