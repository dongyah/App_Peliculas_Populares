package com.example.apprecomendaciones.API

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object PeliculasRepository {
    suspend fun obtenerPeliculasPopulares(apiKey: String, page: Int): Result<RespuestaPeliculas> = withContext(Dispatchers.IO) {
        try {
            val respuesta = ApiClient.service.getPeliculasPopulares(apiKey, page)
            Result.success(respuesta)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}