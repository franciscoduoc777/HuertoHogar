package com.example.login002v.data.repository

import com.example.login002v.data.model.Credential

class AuthRepository {

    fun login(username: String, password: String): Boolean {
        val admin = Credential.Admin
        return username == admin.username && password == admin.password
    }
}
