// Ruta: ui/login/LoginViewModel.kt
package com.example.login002v.ui.login

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.login002v.data.repository.AuthRepository

// Hereda de ViewModel
class LoginViewModel : ViewModel() {

    // el Repositorio.
    // El Repositorio es para comunicarse con la api
    private val repository = AuthRepository()

    // LoginUiState.kt
    var uiState by mutableStateOf(LoginUiState())
        private set // 'private set' significa que solo este archivo puede cambiar la memoria.

    // Esta función se llama CADA VEZ que el usuario teclea una letra en el campo de usuario.
    fun onUsernameChange(newValue: String) {
        // actualiza el 'username' en su memoria.
        uiState = uiState.copy(username = newValue)
    }

    // Igual que la de arriba, pero para la contraseña.
    fun onPasswordChange(newValue: String) {
        uiState = uiState.copy(password = newValue)
    }

    // esta es la función principal se llama cuando el usuario presiona el botón "Entrar".
    fun onLoginClick() {
        // pasamos el usuario y la clave a (el Repositorio).
        val success = repository.login(uiState.username, uiState.password)

        // le dice si funcionó (true) o no (false).
        uiState = if (success) {
            //actualiza la memoria.
            uiState.copy(isLoggedIn = true, errorMessage = null) // Ya entramos, no hay error
        } else {
            //error también actualiza la memoria.
            uiState.copy(errorMessage = "Usuario o contraseña incorrectos") // Ponemos un mensaje de error
        }
    }
}