package com.example.login002v.ui.login
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.login002v.data.repository.AuthRepository

class LoginViewModel : ViewModel() {

    private val repository = AuthRepository()

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onUsernameChange(newValue: String) {
        uiState = uiState.copy(username = newValue)
    }

    fun onPasswordChange(newValue: String) {
        uiState = uiState.copy(password = newValue)
    }

    fun onLoginClick() {
        val success = repository.login(uiState.username, uiState.password)
        uiState = if (success) {
            uiState.copy(isLoggedIn = true, errorMessage = null)
        } else {
            uiState.copy(errorMessage = "Usuario o contraseña incorrectos")
        }
    }
}
