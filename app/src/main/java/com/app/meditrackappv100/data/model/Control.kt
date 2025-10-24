package com.app.meditrackappv100.data.model

data class Control(
    val id: Long? = null,
    val nombre: String,
    val edad: Int,
    val peso: Double,
    val altura: Double,
    val presion: String,
    val comentario: String?,
    val imc: Double,
    val fecha: String,
    val hora: String
)
