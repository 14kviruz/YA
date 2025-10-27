package com.example.ya.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ya.ui.auth.LoginScreen
import com.example.ya.ui.auth.RegisterScreen
import com.example.ya.ui.client.ClientHomeScreen
import com.example.ya.ui.client.ModernHomeScreen
import com.example.ya.ui.client.ProductListScreen
import com.example.ya.ui.client.ProductDetailScreen
import com.example.ya.ui.client.CartScreen
import com.example.ya.ui.client.CheckoutScreen
import com.example.ya.ui.client.OrderHistoryScreen
import com.example.ya.ui.client.ProfileScreen
import com.example.ya.ui.client.SettingsScreen
import com.example.ya.ui.admin.AdminHomeScreen
import com.example.ya.ui.admin.AdminProductsScreen
import com.example.ya.ui.admin.AdminCategoriesScreen
import com.example.ya.ui.admin.AdminUsersScreen
import com.example.ya.ui.admin.AdminOrdersScreen
import com.example.ya.ui.admin.AdminReportsScreen
import com.example.ya.ui.admin.AddProductScreen
import com.example.ya.ui.admin.EditProductScreen
import com.example.ya.ui.admin.AddCategoryScreen
import com.example.ya.ui.admin.EditCategoryScreen

@Composable
fun YANavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // ========== AUTENTICACIÓN ==========
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        
        composable(Screen.Register.route) {
            RegisterScreen(navController = navController)
        }
        
        // ========== CLIENTE ==========
        composable(Screen.ClientHome.route) {
            ModernHomeScreen(navController = navController)
        }
        
        composable(Screen.ProductList.route) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            ProductListScreen(
                navController = navController,
                categoryId = categoryId
            )
        }
        
        composable(Screen.ProductDetail.route) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(
                navController = navController,
                productId = productId
            )
        }
        
        composable(Screen.Cart.route) {
            CartScreen(navController = navController)
        }
        
        composable(Screen.Checkout.route) {
            CheckoutScreen(navController = navController)
        }
        
        composable(Screen.OrderHistory.route) {
            OrderHistoryScreen(navController = navController)
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
        
        // ========== ADMINISTRADOR ==========
        composable(Screen.AdminHome.route) {
            AdminHomeScreen(navController = navController)
        }
        
        composable(Screen.AdminProducts.route) {
            AdminProductsScreen(navController = navController)
        }
        
        composable(Screen.AdminCategories.route) {
            AdminCategoriesScreen(navController = navController)
        }
        
        composable(Screen.AdminUsers.route) {
            AdminUsersScreen(navController = navController)
        }
        
        composable(Screen.AdminOrders.route) {
            AdminOrdersScreen(navController = navController)
        }
        
        composable(Screen.AdminReports.route) {
            AdminReportsScreen(navController = navController)
        }
        
        // ========== PRODUCTOS ADMIN ==========
        composable(Screen.AddProduct.route) {
            AddProductScreen(navController = navController)
        }
        
        composable(Screen.EditProduct.route) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            EditProductScreen(
                navController = navController,
                productId = productId
            )
        }
        
        // ========== CATEGORÍAS ADMIN ==========
        composable(Screen.AddCategory.route) {
            AddCategoryScreen(navController = navController)
        }
        
        composable(Screen.EditCategory.route) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            EditCategoryScreen(
                navController = navController,
                categoryId = categoryId
            )
        }
    }
}
