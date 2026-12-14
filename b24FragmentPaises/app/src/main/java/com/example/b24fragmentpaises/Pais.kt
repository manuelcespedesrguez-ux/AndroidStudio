package com.example.b24fragmentpaises

import java.io.Serializable

data class Pais(
    val nombre: String,
    val poblacion: String,
    val superficie: String,
    val capital: String,
    val banderaResId: Int
) : Serializable {

    override fun toString(): String = nombre

    companion object {
        fun obtenerListaPaises(): List<Pais> {
            return listOf(
                Pais("Austria", "8,932,664", "83,855 km²", "Viena", R.drawable.austria),
                Pais("Bélgica", "11,566,041", "30,528 km²", "Bruselas", R.drawable.belgica),
                Pais("Bulgaria", "6,916,548", "110,994 km²", "Sofía", R.drawable.bulgaria),
                Pais("Croacia", "4,036,355", "56,594 km²", "Zagreb", R.drawable.croatia),
                Pais("Chequia", "10,701,777", "78,866 km²", "Praga", R.drawable.chequia),
                Pais("Dinamarca", "5,840,045", "43,075 km²", "Copenhague", R.drawable.dinamarca),
                Pais("Estonia", "1,330,068", "45,227 km²", "Tallin", R.drawable.estonia),
                Pais("Finlandia", "5,533,793", "338,424 km²", "Helsinki", R.drawable.finland),
                Pais("Francia", "67,439,599", "640,679 km²", "París", R.drawable.francia),
                Pais("Alemania", "83,155,031", "357,021 km²", "Berlín", R.drawable.germany)
            )
        }
    }
}