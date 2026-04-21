package com.example.actividades.actividad4

import com.example.actividades.R

class DatosCategorias {

    fun obtenerCategorias(): List<ModeloCategoria> {
        val listaCategorias = mutableListOf<ModeloCategoria>()

        listaCategorias.add(
            ModeloCategoria(
                id = 1,
                nombreCategoria = "Videojuegos",
                imagenCategoria = R.drawable.videojuegoscategoria
            )
        )

        listaCategorias.add(
            ModeloCategoria(
                id = 2,
                nombreCategoria = "Electrónica",
                imagenCategoria = R.drawable.electronica
            )
        )

        listaCategorias.add(
            ModeloCategoria(
                id = 3,
                nombreCategoria = "Ropa",
                imagenCategoria = R.drawable.ropa
            )
        )

        listaCategorias.add(
            ModeloCategoria(
                id = 4,
                nombreCategoria = "Calzado",
                imagenCategoria = R.drawable.calzado
            )
        )

        listaCategorias.add(
            ModeloCategoria(
                id = 5,
                nombreCategoria = "Papelería",
                imagenCategoria = R.drawable.papeleria
            )
        )

        return listaCategorias
    }
}