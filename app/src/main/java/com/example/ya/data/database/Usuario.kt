package com.example.ya.data.database

data class User(
    val id: String,
    val email: String,
    val name: String,
    val role: UserRole,
    val phone: String?,
    val address: String?,
    val createdAt: String
)

enum class UserRole {
    ADMIN, CLIENT
}