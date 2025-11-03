// Ruta: navigation/AppNav.kt
package com.example.login002v.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

// Importa TODAS tus pantallas
import com.example.login002v.ui.home.HomeScreen
import com.example.login002v.ui.login.LoginScreen
import com.example.login002v.view.* // Importa todas las pantallas de 'view'

@Composable
fun AppNav(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "LoginScreen") {

        // 1. Login
        composable("LoginScreen") {
            LoginScreen(navController)
        }

        // 2. Splash (Bienvenida)
        composable(
            route = "HomeScreen/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: "Usuario"
            HomeScreen(navController = navController, username = username)
        }

        // 3. Menú Principal (con Hamburguesa)
        composable(
            route = "MainMenuScreen/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: "Usuario"
            MainMenuScreen(navController = navController, username = username)
        }

        // 4. Lista "Todos los Productos" (el antiguo DrawerMenu)
        composable(
            route = "DrawerMenu/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: "Usuario"
            DrawerMenu(username = username, navController = navController)
        }

        // 5. Detalle de Producto
        composable(
            route = "ProductoFormScreen/{nombre}/{precio}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("precio") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val precio = backStackEntry.arguments?.getString("precio") ?: ""
            ProductoFormScreen(navController = navController, nombre = nombre, precio = precio)
        }

        // --- 6. NUEVAS RUTAS AÑADIDAS ---

        // Lista de Productos por Categoría
        composable(
            route = "ProductListScreen/{categoryName}",
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
            ProductListScreen(navController = navController, categoryName = categoryName)
        }

        // "Nosotros"
        composable(route = "AboutUsScreen") {
            AboutUsScreen(navController = navController)
        }

        // "Blog"
        composable(route = "BlogScreen") {
            BlogScreen(navController = navController)
        }

        // "Contacto"
        composable(route = "ContactScreen") {
            ContactScreen(navController = navController)
        }
    }
}