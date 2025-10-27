package com.example.ya.ui.client

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ya.ui.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Configuración",
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = NeonBlue
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundWhite
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(BackgroundLight, BackgroundWhite)
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val settingsItems = listOf(
                SettingsItem("Perfil", "Gestiona tu información personal", Icons.Default.Person),
                SettingsItem("Notificaciones", "Configura las notificaciones", Icons.Default.Notifications),
                SettingsItem("Privacidad", "Controla tu privacidad", Icons.Default.Security),
                SettingsItem("Tema", "Cambia el tema de la aplicación", Icons.Default.Palette),
                SettingsItem("Idioma", "Selecciona tu idioma", Icons.Default.Language),
                SettingsItem("Ayuda", "Centro de ayuda y soporte", Icons.Default.Help),
                SettingsItem("Acerca de", "Información de la aplicación", Icons.Default.Info)
            )
            
            items(settingsItems) { item ->
                ModernSettingsCard(
                    item = item,
                    onClick = { /* Acción específica */ }
                )
            }
        }
    }
}

@Composable
fun ModernSettingsCard(
    item: SettingsItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = BackgroundWhite),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(BackgroundWhite, SkyBlue20)
                    )
                )
                .border(
                    1.dp,
                    Brush.linearGradient(
                        colors = listOf(NeonBlue, NeonCyan)
                    ),
                    RoundedCornerShape(16.dp)
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    item.icon,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                    tint = NeonBlue
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Text(
                        text = item.description,
                        fontSize = 14.sp,
                        color = TextMedium
                    )
                }
                
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = TextLight
                )
            }
        }
    }
}

data class SettingsItem(
    val title: String,
    val description: String,
    val icon: ImageVector
)
