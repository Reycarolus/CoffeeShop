package com.example.coffeshops

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_list, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val lista = listOf(
            CartaDatos(R.drawable.images,"Anitco Caffè Greco","St. Italy, Rome"),
            CartaDatos(R.drawable.images2,"Coffee Room","St. Germany, Berlin"),
            CartaDatos(R.drawable.images3,"Coffee Ibiza","St. Colon, Madrid"),
            CartaDatos(R.drawable.images4,"Pudding Coffee Shop","St. Diagonal, Barcelona"),
            CartaDatos(R.drawable.images5,"L'Express","St. Picadilly Circus, London"),
            CartaDatos(R.drawable.images6,"Coffee Corner","St. Àngel Guimerà, Valencia"),
        )

        val adapter = CoffeAdapter(lista) { nombre, textView ->
            abrirOpinionFragment(nombre, textView)
        }

        recyclerView.adapter = adapter

        return view
    }

    private fun abrirOpinionFragment(nombre: String, sharedView: View) {
        val fragment = OpinionFragment().apply {
            arguments = Bundle().apply {
                putString("nombre", nombre)
            }
        }

        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .addSharedElement(sharedView, "titulo_transicion")
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }
}
