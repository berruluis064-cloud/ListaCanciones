package com.example.listacanciones

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CancionAdapter(private val lista: List<Cancion>) :
    RecyclerView.Adapter<CancionAdapter.CancionViewHolder>() {

    class CancionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        val tvArtista: TextView = itemView.findViewById(R.id.tvArtista)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CancionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cancion, parent, false)
        return CancionViewHolder(view)
    }

    override fun onBindViewHolder(holder: CancionViewHolder, position: Int) {
        val cancion = lista[position]
        holder.tvNombre.text = cancion.nombre ?: "Desconocido"
        holder.tvArtista.text = cancion.artista ?: "Desconocido"
    }

    override fun getItemCount(): Int = lista.size
}
