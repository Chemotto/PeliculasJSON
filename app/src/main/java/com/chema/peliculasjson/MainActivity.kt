package com.chema.peliculasjson

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * Actividad principal que carga y muestra una lista de películas desde un JSON.
 */
class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivityJSON"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvPeliculas = findViewById<RecyclerView>(R.id.rvPeliculas)
        rvPeliculas.layoutManager = LinearLayoutManager(this)

        // 1. Leer el JSON desde assets
        val jsonText = readAssetFile(this, "movies.json")
        
        if (jsonText != null) {
            Log.d(TAG, "JSON leído correctamente")

            // Ejercicio 1: Contar y loguear películas
            countAndLogMovies(jsonText, TAG)

            // 2. Parsear con Gson (para logs detallados requeridos anteriormente)
            val moviesGson = parseWithGson(jsonText)
            Log.d(TAG, "Gson parsed ${moviesGson.size} movies")

            // 3. Parsear con Kotlinx Serialization
            val moviesKs = parseWithKotlinx(jsonText)
            Log.d(TAG, "kotlinx.serialization parsed ${moviesKs.size} movies")

            // 4. Mostrar en el RecyclerView (usamos la lista parseada por Gson)
            rvPeliculas.adapter = PeliculasAdapter(moviesGson)
        } else {
            Log.e(TAG, "No se pudo leer el archivo JSON")
        }
    }
}