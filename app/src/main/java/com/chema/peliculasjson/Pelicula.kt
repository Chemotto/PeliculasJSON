package com.chema.peliculasjson

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MoviesResponse(
    @SerializedName("movies")
    @SerialName("movies")
    val movies: List<Pelicula>
)

@Serializable
data class Pelicula(
    @SerializedName("title")
    @SerialName("title")
    val title: String,

    @SerializedName("year")
    @SerialName("year")
    val year: Int,

    @SerializedName("genres")
    @SerialName("genres")
    val genres: List<String>,

    @SerializedName("rating")
    @SerialName("rating")
    val rating: Double,

    @SerializedName("cast")
    @SerialName("cast")
    val cast: List<String>
)
