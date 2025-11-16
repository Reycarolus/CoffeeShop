package com.example.coffeshops

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CoffeAdapter(
    private val lista: List<CartaDatos>,
    private val onItemClick: (String, TextView) -> Unit
) : RecyclerView.Adapter<CoffeAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imagen: ImageView = view.findViewById(R.id.imagenCafeteria)
        val nombre: TextView = view.findViewById(R.id.titulo)
        val ratingBar: RatingBar = view.findViewById(R.id.ratingBar)
        val puntuacion: TextView = view.findViewById(R.id.score)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        // Adaptamos nombres a los de CartaDatos
        holder.nombre.text = item.titulo
        holder.nombre.transitionName = "nombreTransition_$position"
        holder.imagen.setImageResource(item.imagen)
        holder.ratingBar.rating = item.puntuacion
        holder.puntuacion.text = item.puntuacion.toString()

        holder.itemView.setOnClickListener {
            onItemClick(item.titulo, holder.nombre)
        }
    }

    override fun getItemCount(): Int = lista.size
}
