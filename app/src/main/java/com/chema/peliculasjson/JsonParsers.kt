package com.chema.peliculasjson

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.IOException

// --- Modelos para Gson ---

/**
 * Clase contenedora para el array de películas (requisito del ejercicio: MoviesContainerGson).
 */
data class MoviesContainerGson(
    @SerializedName("movies") val movies: List<MovieGson>
)

data class MovieGson(
    @SerializedName("title") val title: String,
    @SerializedName("year") val year: Int,
    @SerializedName("genres") val genres: List<String>,
    @SerializedName("rating") val rating: Double,
    @SerializedName("cast") val cast: List<String>
)

// --- Modelos para Kotlinx Serialization ---

@Serializable
data class MovieKsResponse(
    @SerialName("movies") val movies: List<MovieKs>
)

@Serializable
data class MovieKs(
    @SerialName("title") val title: String,
    @SerialName("year") val year: Int,
    @SerialName("genres") val genres: List<String>,
    @SerialName("rating") val rating: Double,
    @SerialName("cast") val cast: List<String>
)

// --- Funciones de Parsing ---

/**
 * Abre el asset y devuelve el texto o null si falla.
 *
 * @param context El contexto de la aplicación.
 * @param fileName El nombre del archivo en assets.
 * @return El contenido del archivo como String, o null si ocurre un error.
 */
fun readAssetFile(context: Context, fileName: String): String? {
    return try {
        context.assets.open(fileName).bufferedReader().use { it.readText() }
    } catch (e: IOException) {
        Log.e("JsonParsers", "Error leyendo el archivo asset: $fileName", e)
        null
    }
}

/**
 * Cuenta cuántas películas hay en el JSON y lo loguea.
 * Función solicitada para el Ejercicio 1.
 */
fun countAndLogMovies(jsonText: String, tag: String) {
    val movies = parseWithGson(jsonText)
    Log.d(tag, "Total de películas encontradas: ${movies.size}")
}

/**
 * Usa Gson para deserializar el JSON a modelos MovieGson.
 * Cumple con el criterio de usar MoviesContainerGson y no crashear en caso de error.
 *
 * @param jsonText El texto JSON a parsear.
 * @return Una lista de objetos [MovieGson]. Devuelve una lista vacía en caso de error.
 */
fun parseWithGson(jsonText: String): List<MovieGson> {
    return try {
        val gson = Gson()
        // Usamos la clase contenedora MoviesContainerGson según el ejercicio
        val response = gson.fromJson(jsonText, MoviesContainerGson::class.java)
        
        // Verificación extra (opcional pero recomendada): filtrar elementos con título vacío si fuera necesario
        // response.movies.filter { it.title.isNotEmpty() }
        
        response.movies
    } catch (e: Exception) {
        Log.e("JsonParsers", "Error parseando con Gson", e)
        emptyList()
    }
}

/**
 * Usa kotlinx.serialization (annotated @Serializable) para deserializar.
 *
 * @param jsonText El texto JSON a parsear.
 * @return Una lista de objetos [MovieKs]. Devuelve una lista vacía en caso de error.
 */
fun parseWithKotlinx(jsonText: String): List<MovieKs> {
    return try {
        val json = Json { ignoreUnknownKeys = true }
        val response = json.decodeFromString<MovieKsResponse>(jsonText)
        response.movies
    } catch (e: Exception) {
        Log.e("JsonParsers", "Error parseando con Kotlinx", e)
        emptyList()
    }
}

/**
 * Filtra la lista de películas por año mínimo y género.
 * Ejercicio 6.
 *
 * @param movies Lista de películas a filtrar.
 * @param yearMin Año mínimo (inclusivo).
 * @param genre Género que debe contener la película.
 * @return Lista filtrada.
 */
fun filterByYearAndGenre(movies: List<MovieGson>, yearMin: Int, genre: String): List<MovieGson> {
    return movies.filter { it.year >= yearMin && it.genres.contains(genre) }
}
