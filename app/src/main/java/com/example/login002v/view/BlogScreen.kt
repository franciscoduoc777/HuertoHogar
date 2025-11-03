package com.example.login002v.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// Clase simple para los consejos
private data class Consejo(val titulo: String, val descripcion: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BlogScreen(navController: NavController) {

    // Lista de consejos simples
    val consejos = listOf(
        Consejo("Riega por la mañana ☀️", "Regar tus plantas temprano en la mañana permite que el agua se absorba antes de que el sol caliente la evapore. Evita regar de noche para prevenir hongos."),
        Consejo("Come el arcoíris 🍓🥕🥦", "Intenta comer frutas y verduras de diferentes colores cada día. Cada color aporta distintos nutrientes y antioxidantes esenciales para tu salud."),
        Consejo("La magia del Compost ♻️", "No botes tus restos de verduras y cáscaras de huevo. Crear tu propio compost es una forma fantástica de nutrir tu huerto con abono 100% orgánico."),
        Consejo("Planifica tus comidas 📝", "Dedicar un tiempo el fin de semana para planificar tus comidas te ayudará a comer más sano, reducir el desperdicio de alimentos y ahorrar dinero.")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Blog") },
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE8F5E9)) // Fondo verde claro
                .padding(innerPadding)
        ) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(consejos) { consejo ->
                    ConsejoCard(consejo = consejo)
                }
            }
        }
    }
}

// Tarjeta para mostrar cada consejo
@Composable
private fun ConsejoCard(consejo: Consejo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = consejo.titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = consejo.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )
        }
    }
}