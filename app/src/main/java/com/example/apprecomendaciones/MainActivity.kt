package com.example.apprecomendaciones

import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apprecomendaciones.API.CargarPeliculasApi

class MainActivity : AppCompatActivity() {

    private val miApiKey = "040a9eb52cb7133071e3f25b60ba9407"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val botonCargar: Button = findViewById(R.id.botonCargar)
        val listaDePeliculas: TextView = findViewById(R.id.listaDePeliculas)
        val cargando: ProgressBar = findViewById(R.id.cargando)

        botonCargar.setOnClickListener {
            CargarPeliculasApi.cargarPeliculas(
                owner = this,
                textView = listaDePeliculas,
                apiKey = miApiKey,
                boton = botonCargar,
                progressBar = cargando
            )
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}