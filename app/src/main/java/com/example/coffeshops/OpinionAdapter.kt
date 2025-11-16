package com.example.coffeshops

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// El constructor recibe la lista de strings (opiniones) que va a mostrar.
class OpinionAdapter(private val listaOpiniones: List<String>) :
    RecyclerView.Adapter<OpinionAdapter.OpinionViewHolder>() {

    class OpinionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textoOpinion: TextView = itemView.findViewById(R.id.texto_opinion)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OpinionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_opinion_card, parent, false)
        return OpinionViewHolder(view)
    }

    override fun getItemCount(): Int {
        return listaOpiniones.size
    }

    override fun onBindViewHolder(holder: OpinionViewHolder, position: Int) {
        val opinion = listaOpiniones[position]
        holder.textoOpinion.text = opinion
    }
}





