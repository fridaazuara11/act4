package com.example.actividades.actividad4

import com.example.actividades.R

class DatosProductos {

    fun productosVacios(): List<ModeloProducto> {
        val lista = mutableListOf<ModeloProducto>()
        lista.add(
            ModeloProducto(
                imagen = R.drawable.nada,
                nombreProducto = "Sin productos",
                precio = 0.0,
                envioGratis = false,
                descuento = false
            )
        )
        return lista
    }

    fun productosVideojuegos(): List<ModeloProducto> {
        val lista = mutableListOf<ModeloProducto>()

        lista.add(ModeloProducto(R.drawable.redeadredemption, "Red Dead Redemption 2", 320.0, false, true))
        lista.add(ModeloProducto(R.drawable.minecraft, "Minecraft", 700.0, true, false))
        lista.add(ModeloProducto(R.drawable.battlefield1, "Battlefield 1", 345.0, true, false))
        lista.add(ModeloProducto(R.drawable.halo, "Halo Infinite", 117.0, false, false))
        lista.add(ModeloProducto(R.drawable.hll, "Hell Let Loose", 400.0, true, false))

        return lista
    }

    fun productosElectronica(): List<ModeloProducto> {
        val lista = mutableListOf<ModeloProducto>()

        lista.add(ModeloProducto(R.drawable.iphone, "iPhone", 20.0, false, false))
        lista.add(ModeloProducto(R.drawable.laptop, "Laptop", 1100.0, true, true))
        lista.add(ModeloProducto(R.drawable.audifonos, "Audífonos Bluetooth", 3235.0, true, false))
        lista.add(ModeloProducto(R.drawable.smartwatch, "Smartwatch Pro", 5000.0, false, false))
        lista.add(ModeloProducto(R.drawable.tablet, "Tablet Android", 8000.0, true, false))

        return lista
    }

    fun productosRopa(): List<ModeloProducto> {
        val lista = mutableListOf<ModeloProducto>()

        lista.add(ModeloProducto(R.drawable.camisa, "Camisa", 820.0, false, true))
        lista.add(ModeloProducto(R.drawable.playerapolo, "Playera Polo", 1000.0, true, false))
        lista.add(ModeloProducto(R.drawable.mezclilla, "Pantalón de mezclilla", 358.0, true, false))
        lista.add(ModeloProducto(R.drawable.calcetas, "Calcetas", 150.0, false, false))
        lista.add(ModeloProducto(R.drawable.shorts, "Shorts", 180.0, true, false))

        return lista
    }

    fun productosCalzado(): List<ModeloProducto> {
        val lista = mutableListOf<ModeloProducto>()

        lista.add(ModeloProducto(R.drawable.botas, "Botas", 620.0, false, true))
        lista.add(ModeloProducto(R.drawable.tenis, "Tenis", 480.0, true, false))
        lista.add(ModeloProducto(R.drawable.zapatos, "Zapatos", 935.0, true, false))
        lista.add(ModeloProducto(R.drawable.zapatillas, "Zapatillas", 850.0, false, false))
        lista.add(ModeloProducto(R.drawable.chanclas, "Chanclas", 180.0, true, true))

        return lista
    }

    fun productosPapeleria(): List<ModeloProducto> {
        val lista = mutableListOf<ModeloProducto>()

        lista.add(ModeloProducto(R.drawable.tijera, "Tijera", 20.0, false, true))
        lista.add(ModeloProducto(R.drawable.cinta, "Cinta", 100.0, true, false))
        lista.add(ModeloProducto(R.drawable.plumon, "Plumón", 35.0, true, true))
        lista.add(ModeloProducto(R.drawable.lapiz, "Lápiz", 50.0, false, false))
        lista.add(ModeloProducto(R.drawable.boligrafo, "Bolígrafo", 80.0, true, false))

        return lista
    }

    fun seleccionarProductos(categoriaId: Int): List<ModeloProducto> {
        return when (categoriaId) {
            1 -> productosVideojuegos()
            2 -> productosElectronica()
            3 -> productosRopa()
            4 -> productosCalzado()
            5 -> productosPapeleria()
            else -> productosVacios()
        }
    }

    fun calcularDescuento(precioOriginal: Double): Double {
        val descuento = 0.20
        return precioOriginal - (precioOriginal * descuento)
    }
}