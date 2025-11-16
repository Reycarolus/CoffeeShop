package com.example.coffeshops

import android.os.Bundle
import androidx.transition.TransitionInflater
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView

class OpinionFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Indicamos al sistema que este fragmento participa en una transición de elementos compartidos
        //Se infla la transición 'move' que mueve la vista de este fragmento

        sharedElementEnterTransition = TransitionInflater.from(requireContext())
            .inflateTransition(android.R.transition.move)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_opinion, container, false)

        val nombre = arguments?.getString("nombre")
        val textViewNombre = view.findViewById<TextView>(R.id.titulo_detalle)
        textViewNombre.text = nombre

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //Encontrar las vistas
        val tituloOpninion: TextView = view.findViewById(R.id.titulo_detalle)
        val descripcionOpiniones: RecyclerView = view.findViewById(R.id.recycler_opiniones)

        tituloOpninion.transitionName = "titulo_transicion"

        // Aquí es donde configurarías el RecyclerView para mostrar las opiniones.

        //Lista de opiniones
        val listaOpiniones = listOf(
            "Muy recomendable. Volveré seguro",
            "Acogedor. Muy buen ambiente",
            "Buenos precios",
            "Servicio algo flojo",
            "Para repetir... extensa carta de cafés"
        )

        //Crear e instanciar el adaptador para las opiniones
        val adapter = OpinionAdapter(listaOpiniones)

        // c. Asignar el adaptador al RecyclerView.
        descripcionOpiniones.adapter = adapter

    }
}
