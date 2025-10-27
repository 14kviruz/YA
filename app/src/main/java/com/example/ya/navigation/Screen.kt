package com.example.ya.navigation

sealed class Screen(val route: String) {
    // Autenticación
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    
    // Cliente
    object ClientHome : Screen("client_home")
    object ProductList : Screen("product_list/{categoryId}") {
        fun createRoute(categoryId: String) = "product_list/$categoryId"
    }
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object OrderHistory : Screen("order_history")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    
    // Administrador
    object AdminHome : Screen("admin_home")
    object AdminProducts : Screen("admin_products")
    object AdminCategories : Screen("admin_categories")
    object AdminUsers : Screen("admin_users")
    object AdminOrders : Screen("admin_orders")
    object AdminReports : Screen("admin_reports")
    
    // Productos Admin
    object AddProduct : Screen("add_product")
    object EditProduct : Screen("edit_product/{productId}") {
        fun createRoute(productId: String) = "edit_product/$productId"
    }
    
    // Categorías Admin
    object AddCategory : Screen("add_category")
    object EditCategory : Screen("edit_category/{categoryId}") {
        fun createRoute(categoryId: String) = "edit_category/$categoryId"
    }
}
