package com.chema.peliculasjson

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PeliculasAdapter(private val peliculas: List<MovieGson>) :
    RecyclerView.Adapter<PeliculasAdapter.PeliculaViewHolder>() {

    class PeliculaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitulo: TextView = view.findViewById(R.id.tvTitulo)
        val tvDirector: TextView = view.findViewById(R.id.tvDirector) // Reusamos para cast
        val tvAnio: TextView = view.findViewById(R.id.tvAnio)
        val tvGenero: TextView = view.findViewById(R.id.tvGenero) // Reusamos para rating
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PeliculaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pelicula, parent, false)
        return PeliculaViewHolder(view)
    }

    override fun onBindViewHolder(holder: PeliculaViewHolder, position: Int) {
        val pelicula = peliculas[position]
        holder.tvTitulo.text = pelicula.title
        holder.tvAnio.text = pelicula.year.toString()
        
        // Adaptamos los campos nuevos a los TextViews existentes
        holder.tvDirector.text = "Cast: ${pelicula.cast.take(2).joinToString(", ")}"
        holder.tvGenero.text = "${pelicula.genres.firstOrNull()} | ⭐ ${pelicula.rating}"
    }

    override fun getItemCount(): Int = peliculas.size
}