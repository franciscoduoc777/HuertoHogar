// Ruta: ui/login/LoginScreen.kt
package com.example.login002v.ui.login

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun LoginScreen(navController: NavController) {
    // Necesitamos el 'context' para poder mostrar el Toast (el mensaje de error)
    val context = LocalContext.current

    // Estas variables 'remember' guardan lo que el usuario escribe en los campos
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Usamos un Box para poner el color de fondo verde claro
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
    ) {
        // Esta Columna centra todo el contenido en medio de la pantalla
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // El título de bienvenida
            Text(
                text = " Bienvenido a Huerto Hogar ", // El texto que me diste
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = Color(0xFF1B5E20), // Verde oscuro
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Campo de texto para el email
            TextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Usuario (email)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), // Para que aparezca el teclado de email
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )

            // Campo de texto para la contraseña
            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(), // Esto oculta la contraseña (pone ••••)
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), // Teclado de contraseña
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            )

            // El botón de login
            Button(
                onClick = {
                    // Aquí validamos los usuarios
                    val isAdmin = username == "admin" && password == "123"
                    val isDuoc = username.lowercase() == "alumno@duocuc.cl" && password == "123"


                    if (isAdmin || isDuoc) {
                        // Lo mandamos a la pantalla de bienvenida (el splash)
                        navController.navigate("HomeScreen/${username}") {
                            // usuario no puede "volver" al login con el botón de atrás.
                            popUpTo("LoginScreen") { inclusive = true }
                        }
                    } else {
                        // Si se equivoca, le mostramos un mensaje
                        Toast.makeText(context, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Iniciar sesión")
            }
        }
    }
}

// Esto es solo para poder ver el diseño en Android Studio sin correr la app
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    val navController = rememberNavController()
    LoginScreen(navController)
}