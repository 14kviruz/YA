package com.example.ya.ui.client

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.ya.data.model.Category
import com.example.ya.data.model.Product
import com.example.ya.ui.*
import com.example.ya.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernHomeScreen(
    navController: NavController,
    productViewModel: ProductViewModel = viewModel()
) {
    var showSideMenu by remember { mutableStateOf(false) }
    val uiState by productViewModel.uiState.collectAsState()
    
    LaunchedEffect(Unit) {
        productViewModel.loadCategories()
        productViewModel.loadProducts()
    }
    
    Box(modifier = Modifier.fillMaxSize()) {
        // Contenido principal
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(BackgroundLight, BackgroundWhite)
                    )
                )
        ) {
            // Header con nombre de usuario
            item {
                ModernHeader(
                    userName = "Usuario Tech",
                    onMenuClick = { showSideMenu = true },
                    onCartClick = { navController.navigate("cart") }
                )
            }
            
            // Categorías destacadas
            item {
                ModernCategoriesSection(
                    categories = uiState.categories,
                    onCategoryClick = { categoryId ->
                        navController.navigate("product_list/$categoryId")
                    }
                )
            }
            
            // Productos destacados
            item {
                ModernProductsSection(
                    products = uiState.products,
                    onProductClick = { productId ->
                        navController.navigate("product_detail/$productId")
                    }
                )
            }
        }
        
        // Menú lateral deslizable
        if (showSideMenu) {
            ModernSideMenu(
                onDismiss = { showSideMenu = false },
                onNavigate = { route ->
                    showSideMenu = false
                    navController.navigate(route)
                },
                onLogout = {
                    showSideMenu = false
                    navController.navigate("login") {
                        popUpTo("client_home") { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
fun ModernHeader(
    userName: String,
    onMenuClick: () -> Unit,
    onCartClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .shadow(8.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = BackgroundWhite),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onMenuClick,
                    modifier = Modifier
                        .background(
                            Brush.radialGradient(
                                colors = listOf(NeonBlue, ButtonNeon)
                            ),
                            RoundedCornerShape(12.dp)
                        )
                ) {
                    Icon(
                        Icons.Default.Menu,
                        contentDescription = "Menú",
                        tint = BackgroundWhite
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = "¡Hola, $userName!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Text(
                        text = "Bienvenido a TechStore",
                        fontSize = 14.sp,
                        color = TextMedium
                    )
                }
            }
            
            IconButton(
                onClick = onCartClick,
                modifier = Modifier
                    .background(
                        Brush.radialGradient(
                            colors = listOf(NeonCyan, SkyBlue80)
                        ),
                        RoundedCornerShape(12.dp)
                    )
            ) {
                Icon(
                    Icons.Default.ShoppingCart,
                    contentDescription = "Carrito",
                    tint = BackgroundWhite
                )
            }
        }
    }
}

@Composable
fun ModernCategoriesSection(
    categories: List<Category>,
    onCategoryClick: (String) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Categorías",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                ModernCategoryCard(
                    category = category,
                    onClick = { onCategoryClick(category.id) }
                )
            }
        }
    }
}

@Composable
fun ModernCategoryCard(
    category: Category,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(140.dp)
            .height(120.dp)
            .clickable { onClick() }
            .shadow(6.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = BackgroundWhite),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(SkyBlue20, BackgroundWhite)
                    )
                )
                .border(
                    2.dp,
                    Brush.linearGradient(
                        colors = listOf(NeonBlue, NeonCyan)
                    ),
                    RoundedCornerShape(16.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Default.Computer,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = NeonBlue
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = category.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun ModernProductsSection(
    products: List<Product>,
    onProductClick: (String) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Productos Destacados",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(products) { product ->
                ModernProductCard(
                    product = product,
                    onClick = { onProductClick(product.id) }
                )
            }
        }
    }
}

@Composable
fun ModernProductCard(
    product: Product,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .height(280.dp)
            .clickable { onClick() }
            .shadow(8.dp, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = BackgroundWhite),
        shape = RoundedCornerShape(20.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(BackgroundWhite, SkyBlue20)
                    )
                )
                .border(
                    2.dp,
                    Brush.linearGradient(
                        colors = listOf(NeonBlue, NeonCyan)
                    ),
                    RoundedCornerShape(20.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Imagen del producto (placeholder)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(SkyBlue60, NeonLight)
                            ),
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Computer,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = NeonBlue
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = product.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark,
                    maxLines = 2
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = product.description,
                    fontSize = 12.sp,
                    color = TextMedium,
                    maxLines = 2
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$${String.format("%.2f", product.price)}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonBlue
                    )
                    
                    Button(
                        onClick = onClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NeonBlue
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .border(
                                1.dp,
                                ButtonBorder,
                                RoundedCornerShape(20.dp)
                            )
                    ) {
                        Text(
                            text = "Ver",
                            color = BackgroundWhite,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ModernSideMenu(
    onDismiss: () -> Unit,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    val slideOffset by animateFloatAsState(
        targetValue = if (true) 0f else -1f,
        animationSpec = tween(300),
        label = "slide"
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .clickable { onDismiss() }
    ) {
        Card(
            modifier = Modifier
                .fillMaxHeight()
                .width(280.dp)
                .offset(x = (slideOffset * 280).dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(BackgroundWhite, SkyBlue20)
                    )
                ),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                // Header del menú
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TechStore",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    
                    IconButton(onClick = onDismiss) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = "Cerrar",
                            tint = TextDark
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Opciones del menú
                val menuItems = listOf(
                    MenuItem("Inicio", Icons.Default.Home, "client_home"),
                    MenuItem("Productos", Icons.Default.Computer, "admin_products"),
                    MenuItem("Categorías", Icons.Default.Category, "admin_categories"),
                    MenuItem("Carrito", Icons.Default.ShoppingCart, "cart"),
                    MenuItem("Pedidos", Icons.Default.Receipt, "order_history"),
                    MenuItem("Perfil", Icons.Default.Person, "profile"),
                    MenuItem("Configuración", Icons.Default.Settings, "settings")
                )
                
                menuItems.forEach { item ->
                    ModernMenuItem(
                        item = item,
                        onClick = { onNavigate(item.route) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Botón de salir
                Button(
                    onClick = onLogout,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonBlue
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            2.dp,
                            ButtonBorder,
                            RoundedCornerShape(16.dp)
                        )
                ) {
                    Icon(
                        Icons.Default.ExitToApp,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Cerrar Sesión",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun ModernMenuItem(
    item: MenuItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = BackgroundWhite),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                item.icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = NeonBlue
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Text(
                text = item.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = TextDark
            )
        }
    }
}

data class MenuItem(
    val title: String,
    val icon: ImageVector,
    val route: String
)
