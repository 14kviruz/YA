package com.example.ya.data.database

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val categoryId: String,
    val imageUrl: String,
    val stock: Int,
    val isActive: Boolean
)
