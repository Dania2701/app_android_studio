package com.example.loginapp

import java.util.*

data class Noticia(
    val titulo: String = "",
    val bajada: String = "",
    val cuerpo: String = "",
    val urlImagen: String = "",
    val fecha: Date? = null
)
