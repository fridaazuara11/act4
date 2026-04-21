package com.example.actividades

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.example.actividades.actividad4.NavegacionTiendaApp
import com.example.actividades.ui.theme.ActividadesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ActividadesTheme {

                NavegacionTiendaApp()
                // NavegacionEdadApp()

            }
        }
    }
}