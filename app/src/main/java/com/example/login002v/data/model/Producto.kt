package com.example.login002v.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val precio: String,
    val cantidad: String,
    val direccion: String,

    // --- ¡AQUÍ ESTÁ LA CORRECCIÓN! ---
    // Estos nombres ahora deben coincidir con los que usas en ProductoFormScreen
    val conCajonMadera: Boolean,
    val descuentoDuoc: Boolean
)