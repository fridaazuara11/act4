package com.example.actividades.actividad4

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavegacionTiendaApp() {
    val navController = rememberNavController()
    val categorias = remember { DatosCategorias().obtenerCategorias() }
    val categoriaSeleccionada = remember { mutableStateOf(0) }

    NavHost(
        navController = navController,
        startDestination = "inicio_tienda"
    ) {
        composable("inicio_tienda") {
            VistaCategorias(
                navController = navController,
                listaCategorias = categorias,
                categoriaSeleccionada = categoriaSeleccionada
            )
        }

        composable("lista_productos") {
            VistaProductos(
                navController = navController,
                categoriaElegida = categoriaSeleccionada
            )
        }
    }
}