// Ruta: view/MainMenuScreen.kt
package com.example.login002v.view

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.* // Import all icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.login002v.data.model.ProductoItem
import com.example.login002v.data.model.productList
import kotlinx.coroutines.launch
import kotlin.random.Random

// Clase para Categorías (ahora incluye su ruta/nombre)
private data class Categoria(val titulo: String, val descripcion: String, val routeName: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuScreen(
    username: String,
    navController: NavController
) {
    val randomProducts = remember { productList.shuffled().take(3) }
    val categorias = listOf(
        Categoria("Frutas Frescas", "Nuestra selección de frutas...", "Frutas Frescas"),
        Categoria("Verduras Orgánicas", "Descubre nuestra gama de verduras...", "Verduras Orgánicas"),
        Categoria("Productos Orgánicos", "Nuestros productos orgánicos están...", "Productos Orgánicos"),
        Categoria("Lácteos", "Los productos lácteos de HuertoHogar...", "Lácteos")
    )

    // --- LÓGICA DEL MENÚ HAMBURGUESA ---
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp))
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.List, null) },
                    label = { Text("Todos los Productos") },
                    selected = false,
                    onClick = {
                        navController.navigate("DrawerMenu/$username")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Info, null) },
                    label = { Text("Nosotros") },
                    selected = false,
                    onClick = {
                        navController.navigate("AboutUsScreen")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Book, null) },
                    label = { Text("Blog") },
                    selected = false,
                    onClick = {
                        navController.navigate("BlogScreen")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Email, null) },
                    label = { Text("Contacto") },
                    selected = false,
                    onClick = {
                        navController.navigate("ContactScreen")
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        // --- FIN LÓGICA MENÚ ---

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Bienvenido, $username") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF1B5E20), // Verde oscuro
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    ),
                    navigationIcon = {
                        // Icono de Hamburguesa
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    }
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE8F5E9)) // Fondo verde claro
                    .padding(innerPadding)
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    item {
                        Text("Nuestras Categorías", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20), modifier = Modifier.padding(bottom = 12.dp))
                    }
                    items(categorias) { categoria ->
                        // --- TARJETA DE CATEGORÍA AHORA NAVEGA ---
                        CategoriaCard(categoria = categoria, onClick = {
                            navController.navigate("ProductListScreen/${categoria.routeName}")
                        })
                    }
                    item {
                        Row(modifier = Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Productos Destacados", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20), modifier = Modifier.weight(1f))
                            TextButton(onClick = { navController.navigate("DrawerMenu/$username") }) {
                                Text("Ver todo")
                            }
                        }
                    }
                    items(randomProducts) { producto ->
                        ProductoCard(producto = producto, navController = navController, showStock = false)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CategoriaCard(categoria: Categoria, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        onClick = onClick, // <-- Acción de clic
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(categoria.titulo, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            Text(categoria.descripcion, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray, maxLines = 2) // Max 2 líneas
        }
    }
}

// --- TARJETA DE PRODUCTO ACTUALIZADA ---
// (La hacemos pública sacando 'private' y la movemos fuera)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoCard(
    producto: ProductoItem,
    navController: NavController,
    showStock: Boolean = false // Nuevo parámetro
) {
    val precio = (producto.precioBase).toString() // Usamos precio base
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        onClick = {
            val encodedName = Uri.encode(producto.nombre)
            navController.navigate("ProductoFormScreen/$encodedName/$precio")
        },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = producto.drawableId),
                contentDescription = producto.nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(producto.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                Text("$$precio CLP / kg", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                if (showStock) { // Mostramos stock si se pide
                    Text("Stock: ${producto.stock} un.", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainMenuScreenPreview() {
    MainMenuScreen(username = "Francisco", navController = rememberNavController())
}