package com.example.apprecomendaciones.API


data class Pelicula(
    val title: String,
    val release_date: String
)

data class RespuestaPeliculas(
    val results: List<Pelicula>
)