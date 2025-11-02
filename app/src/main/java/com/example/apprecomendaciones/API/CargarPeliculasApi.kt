package com.example.apprecomendaciones.API


import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

object CargarPeliculasApi {

    fun cargarPeliculas(
        owner: LifecycleOwner,
        textView: TextView,
        apiKey: String,
        boton: Button,
        progressBar: ProgressBar
    ) {
        progressBar.visibility = View.VISIBLE
        boton.isEnabled = false

        owner.lifecycleScope.launch {
            val resultado = PeliculasRepository.obtenerPeliculasPopulares(apiKey, 1)

            progressBar.visibility = View.GONE
            boton.isEnabled = true

            resultado.onSuccess { respuesta ->
                val listaPeliculas = respuesta.results
                if (listaPeliculas.isEmpty()) {
                    Toast.makeText(textView.context, "No se encontraron películas", Toast.LENGTH_SHORT).show()
                    return@onSuccess
                }

                val datos = listaPeliculas.map { pelicula ->
                    val anio = if (pelicula.release_date.length >= 4) pelicula.release_date.substring(0, 4) else "?"
                    "• ${pelicula.title} ($anio)"
                }

                textView.text = datos.joinToString(separator = "\n\n")

                Log.d("WS_PELICULAS", "items=${listaPeliculas.size}")

            }.onFailure { error ->
                Log.e("WS_PELICULAS_ERR", "Falló la llamada a la API", error)
                Toast.makeText(textView.context, "Error al cargar: ${error.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}