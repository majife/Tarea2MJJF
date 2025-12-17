package com.example.tarea2mjjf

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PikminAdapter(
    private val lista: List<Pikmin>,
    private val onItemClick: (Pikmin) -> Unit
) : RecyclerView.Adapter<PikminAdapter.PikminViewHolder>() {

    class PikminViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val img: ImageView = itemView.findViewById(R.id.imgPikmin)
        val txt: TextView = itemView.findViewById(R.id.txtNombre)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PikminViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pikmin, parent, false)
        return PikminViewHolder(view)
    }


    override fun onBindViewHolder(holder: PikminViewHolder, position: Int) {
        val pikmin = lista[position]
        holder.txt.text = pikmin.nombre
        holder.img.setImageResource(pikmin.imagenResId)

        holder.itemView.setOnClickListener { onItemClick(pikmin) }
    }

    override fun getItemCount(): Int = lista.size
}
