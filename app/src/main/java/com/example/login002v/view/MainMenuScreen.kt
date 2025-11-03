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
import androidx.compose.material.icons.filled.* // íconos de Material 3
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
import com.example.login002v.data.model.ProductoItem // Traemos ProductoItem
import com.example.login002v.data.model.productList // la lista de productos
import kotlinx.coroutines.launch // Para poder abrir y cerrar el menú
import kotlin.random.Random

// Un molde simple solo para este archivo, para organizar las categorías.
private data class Categoria(val titulo: String, val descripcion: String, val routeName: String)

@OptIn(ExperimentalMaterial3Api::class) // Necesario para el Drawer y el Scaffold
@Composable
fun MainMenuScreen(
    username: String,
    navController: NavController
) {
    // Tomamos 3 productos al azar de la lista.
    // Usamos 'remember' para que no cambien cada vez que la pantalla se redibuja
    val randomProducts = remember { productList.shuffled().take(3) }

    // La lista de categorías que vamos a mostrar
    val categorias = listOf(
        Categoria("Frutas Frescas", "Nuestra selección de frutas...", "Frutas Frescas"),
        Categoria("Verduras Orgánicas", "Descubre nuestra gama de verduras...", "Verduras Orgánicas"),
        Categoria("Productos Orgánicos", "Nuestros productos orgánicos están...", "Productos Orgánicos"),
        Categoria("Lácteos", "Los productos lácteos de HuertoHogar...", "Lácteos")
    )

    // Esto es para controlar el menú hamburguesa
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope() // El 'scope' es necesario para 'launch' la acción de abrir/cerrar

    // Esta es la estructura principal que permite tener el menú deslizable
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            // Esto es lo que se ve *dentro* del menú cuando se abre
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp)) // Un espacio arriba

                // Cada uno es un botón del menú
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.List, null) },
                    label = { Text("Todos los Productos") },
                    selected = false, // 'selected = false' para que no se quede marcado
                    onClick = {
                        navController.navigate("DrawerMenu/$username") // Navega
                        scope.launch { drawerState.close() } // Y cierra el menú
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
        // 'Scaffold' es el esqueleto de la pantalla (barra superior, contenido, etc.)
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Bienvenido, $username") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF1B5E20), // Fondo verde oscuro
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    ),
                    // El botón de la hamburguesa
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() } // Al hacer clic, abrimos el menú
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    }
                )
            }
        ) { innerPadding -> // El padding que deja la barra superior
            // El 'Box' principal que nos da el fondo verde claro
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE8F5E9))
                    .padding(innerPadding) // Aplicamos el padding
            ) {
                // Usamos LazyColumn para que todo sea deslizable y eficiente
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    // Título de la primera sección
                    item {
                        Text("Nuestras Categorías", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20), modifier = Modifier.padding(bottom = 12.dp))
                    }
                    // Creamos una tarjeta por cada ítem en la lista 'categorias'
                    items(categorias) { categoria ->
                        CategoriaCard(categoria = categoria, onClick = {
                            // Cuando hacen clic, los mandamos a la lista filtrada
                            // Pasamos el username (para el descuento) y el nombre de la categoría
                            navController.navigate("ProductListScreen/$username/${categoria.routeName}")
                        })
                    }
                    // Título de la segunda sección
                    item {
                        Row(modifier = Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Productos Destacados", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20), modifier = Modifier.weight(1f))
                            // El botón de "Ver todo" que lleva a la lista completa
                            TextButton(onClick = { navController.navigate("DrawerMenu/$username") }) {
                                Text("Ver todo")
                            }
                        }
                    }
                    // Mostramos las 3 tarjetas de productos al azar
                    items(randomProducts) { producto ->
                        ProductoCard(
                            producto = producto,
                            navController = navController,
                            username = username,
                            showStock = false // En el menú principal no mostramos el stock
                        )
                    }
                }
            }
        }
    }
}

// Una función que dibuja la tarjeta de categoría.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CategoriaCard(categoria: Categoria, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        onClick = onClick, // La acción que definimos arriba
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(categoria.titulo, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            Text(categoria.descripcion, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray, maxLines = 2)
        }
    }
}


// Esta función es 'public' (no tiene 'private') porque la usamos en OTROS archivos
// en DrawerMenu y ProductListScreen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoCard(
    producto: ProductoItem,
    navController: NavController,
    username: String, // Lo necesitamos para pasarlo al formulario (por el descuento Duoc)
    showStock: Boolean = false // Un "switch" para decidir si mostramos el stock o no
) {
    val precio = (producto.precioBase).toString() // Usamos el precio base
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        onClick = {
            // Al hacer clic, mandamos al usuario al formulario con toda la info
            val encodedName = Uri.encode(producto.nombre) // Codificamos por si tiene espacios
            navController.navigate("ProductoFormScreen/$username/$encodedName/$precio")
        },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // La fotito del producto
            Image(
                painter = painterResource(id = producto.drawableId),
                contentDescription = producto.nombre,
                contentScale = ContentScale.Crop, // Para que la foto llene el espacio
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp)) // Bordes redondeados
            )
            Spacer(modifier = Modifier.width(16.dp))
            // Columna para el texto
            Column(modifier = Modifier.weight(1f)) {
                Text(producto.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                Text("$$precio CLP / kg", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)

                // Si 'showStock' es verdadero, entonces mostramos esta línea de texto
                if (showStock) {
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