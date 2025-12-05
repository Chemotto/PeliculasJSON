package com.chema.peliculasjson

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class JsonParsersTest {

    private fun getJsonFromResources(): String {
        val classLoader = javaClass.classLoader
        val resource = classLoader?.getResource("movies.json")
        // Leemos el archivo como texto desde el recurso de prueba
        return File(resource!!.file).readText()
    }

    @Test
    fun testParseWithGson_ValidJson() {
        val jsonText = getJsonFromResources()
        val movies = parseWithGson(jsonText)
        assertEquals("Gson debería devolver 22 películas", 22, movies.size)
        assertEquals("La búsqueda del tiempo perdido", movies[0].title)
    }

    @Test
    fun testParseWithKotlinx_ValidJson() {
        val jsonText = getJsonFromResources()
        val movies = parseWithKotlinx(jsonText)
        assertEquals("kotlinx.serialization debería devolver 22 películas", 22, movies.size)
        assertEquals("La búsqueda del tiempo perdido", movies[0].title)
    }

    @Test
    fun testParseWithGson_MalformedJson() {
        val malformedJson = "{ \"movies\": [ { \"title\": \"Broken JSON\" " 
        val movies = parseWithGson(malformedJson)
        assertTrue("Gson debería devolver lista vacía ante JSON mal formado", movies.isEmpty())
    }

    @Test
    fun testParseWithKotlinx_MalformedJson() {
        val malformedJson = "{ \"movies\": [ { \"title\": \"Broken JSON\" " 
        val movies = parseWithKotlinx(malformedJson)
        assertTrue("Kotlinx debería devolver lista vacía ante JSON mal formado", movies.isEmpty())
    }

    @Test
    fun simulacionLogcat() {
        // Este test simula lo que verás en Logcat al ejecutar la app
        val jsonText = getJsonFromResources()
        val movies = parseWithGson(jsonText)
        val moviesKs = parseWithKotlinx(jsonText)

        println("\n====== SIMULACIÓN LOGCAT (MainActivityJSON) ======")
        println("D/MainActivityJSON: JSON leído correctamente")
        
        // Salida del Ejercicio 1
        println("D/MainActivityJSON: Total de películas encontradas: ${movies.size}")
        
        // Salidas de parsing
        println("D/MainActivityJSON: Gson parsed ${movies.size} movies")
        println("D/MainActivityJSON: kotlinx.serialization parsed ${moviesKs.size} movies")
        println("==================================================\n")
    }
    
    @Test
    fun testFilterByYearAndGenre() {
        // Creamos una lista de películas dummy para testear
        val movies = listOf(
            MovieGson("Movie A", 2020, listOf("Drama"), 8.0, listOf()),
            MovieGson("Movie B", 2022, listOf("Action"), 7.0, listOf()),
            MovieGson("Movie C", 2019, listOf("Action"), 6.0, listOf()), // Año menor al filtro
            MovieGson("Movie D", 2023, listOf("Drama", "Action"), 9.0, listOf()) // Cumple ambos
        )

        // Caso 1: Filtro que devuelve coincidencias (Action >= 2020)
        // Debería devolver Movie B (2022, Action) y Movie D (2023, Drama, Action)
        val result1 = filterByYearAndGenre(movies, 2020, "Action")
        assertEquals("Debería haber 2 películas de Acción desde 2020", 2, result1.size)
        assertTrue(result1.any { it.title == "Movie B" })
        assertTrue(result1.any { it.title == "Movie D" })

        // Caso 2: Filtro sin coincidencias (Comedy >= 2020)
        val result2 = filterByYearAndGenre(movies, 2020, "Comedy")
        assertTrue("No debería haber películas de Comedia", result2.isEmpty())

        // Caso 3: Lista vacía
        val result3 = filterByYearAndGenre(emptyList(), 2020, "Action")
        assertTrue("Filtrar lista vacía debe devolver lista vacía", result3.isEmpty())
        
        // Caso 4: Filtro por año (Action >= 2023)
        val result4 = filterByYearAndGenre(movies, 2023, "Action")
        assertEquals("Solo debería haber 1 película", 1, result4.size)
        assertEquals("Movie D", result4[0].title)
    }
}