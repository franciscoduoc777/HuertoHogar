package com.example.login002v.ui.login
// 'data class' significa que esto es solo un contenedor de datos
// Es donde el LoginViewModel anota
data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isLoggedIn: Boolean = false,
    val errorMessage: String? = null
)
