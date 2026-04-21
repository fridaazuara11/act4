package com.example.actividades.actividad4

data class ModeloProducto(
    val imagen: Int,
    val nombreProducto: String,
    val precio: Double,
    val envioGratis: Boolean,
    val descuento: Boolean
)