// Ruta: view/ProductoFormScreen.kt
package com.example.login002v.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.login002v.R // Importante para R.drawable
import com.example.login002v.data.model.Producto
import com.example.login002v.viewmodel.ProductoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoFormScreen(
    navController: NavController,
    nombre: String,
    precio: String
) {
    var cantidad by remember { mutableStateOf(TextFieldValue("")) }
    var direccion by remember { mutableStateOf(TextFieldValue("")) }
    var conCajonMadera by remember { mutableStateOf(false) }
    var descuentoDuoc by remember { mutableStateOf(false) }

    val viewModel: ProductoViewModel = viewModel()
    val productos: List<Producto> by viewModel.productos.collectAsState()

    // --- LÓGICA DE FOTO CORREGIDA ---
    val imagenId = when (nombre) {
        // Frutas
        "Manzanas Fuji" -> R.drawable.manzana
        "Naranjas Valencia" -> R.drawable.naranja
        "Plátanos Cavendish" -> R.drawable.platano

        // Verduras
        "Zanahorias Orgánicas" -> R.drawable.zanahoria
        "Espinacas Frescas" -> R.drawable.espinaca
        "Pimientos Tricolores" -> R.drawable.pimientos // <-- CORREGIDO

        // Orgánicos
        "Miel Orgánica" -> R.drawable.miel // <-- CORREGIDO
        "Quinua Orgánica" -> R.drawable.quinoa

        // Lácteos
        "Leche Entera" -> R.drawable.leche // <-- CORREGIDO

        // Caso por defecto (Tu logo de Duoc)
        else -> R.drawable.placeholder_huerto
    }

    Scaffold(
        // Barra de título con botón de volver
        topBar = {
            TopAppBar(
                title = { Text(nombre) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1B5E20),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        // Fondo verde
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE8F5E9))
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Foto
                item {
                    Image(
                        painter = painterResource(id = imagenId),
                        contentDescription = nombre,
                        modifier = Modifier
                            .height(170.dp)
                            .fillMaxWidth(),
                        contentScale = ContentScale.Crop
                    )
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }

                // Nombre y Precio
                item {
                    Text(text = nombre, style = MaterialTheme.typography.headlineSmall)
                    Text(text = "Precio: $$precio CLP", style = MaterialTheme.typography.bodyLarge)
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }

                // Formulario
                item {
                    OutlinedTextField(
                        value = cantidad,
                        onValueChange = { cantidad = it },
                        label = { Text("Cantidad") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item { Spacer(modifier = Modifier.height(8.dp)) }
                item {
                    OutlinedTextField(
                        value = direccion,
                        onValueChange = { direccion = it },
                        label = { Text("Dirección") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                // Checkboxes
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Checkbox(checked = conCajonMadera, onCheckedChange = { conCajonMadera = it })
                        Text("Incluir cajón de madera")
                    }
                }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Checkbox(checked = descuentoDuoc, onCheckedChange = { descuentoDuoc = it })
                        Text("Descuento Cliente Duoc")
                    }
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }

                // Botón
                item {
                    Button(
                        onClick = {
                            val producto = Producto(
                                nombre = nombre,
                                precio = precio,
                                cantidad = cantidad.text,
                                direccion = direccion.text,
                                conCajonMadera = conCajonMadera,
                                descuentoDuoc = descuentoDuoc
                            )
                            viewModel.guardarProducto(producto)
                            cantidad = TextFieldValue("")
                            direccion = TextFieldValue("")
                            conCajonMadera = false
                            descuentoDuoc = false
                        },
                        enabled = cantidad.text.isNotBlank() && direccion.text.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Confirmar Pedido")
                    }
                }

                // Lista de pedidos
                item { Spacer(modifier = Modifier.height(16.dp)) }
                item {
                    Text("Pedidos realizados: ", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.fillMaxWidth())
                }

                if (productos.isNotEmpty()) {
                    items(productos) { producto ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "${producto.nombre} - $${producto.precio} CLP",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Text(
                                    text = "Cantidad: ${producto.cantidad}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = "Direccion: ${producto.direccion}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                } else {
                    item {
                        Text(
                            "No hay pedidos realizados",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            } // Fin LazyColumn
        } // Fin Box
    } // Fin Scaffold
}


@Preview(showBackground = true)
@Composable
fun PreviewProductoFormScreen() {
    ProductoFormScreen(
        navController = rememberNavController(),
        nombre = "Pimientos Tricolores", // Probamos con uno de los nuevos
        precio = "1500"
    )
}