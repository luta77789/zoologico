package com.example.billetera.ui.list

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.billetera.R
import com.example.billetera.data.local.AnimalEntity

class AnimalAdapter(
    private val items: List<AnimalEntity>,
    private val onClick: (AnimalEntity) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    inner class AnimalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivAnimal: ImageView = view.findViewById(R.id.ivAnimal)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvSpecies: TextView = view.findViewById(R.id.tvSpecies)
        val tvHabitat: TextView = view.findViewById(R.id.tvHabitat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_animal, parent, false)
        return AnimalViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        val animal = items[position]

        holder.tvName.text = animal.nombre
        holder.tvSpecies.text = animal.especie
        holder.tvHabitat.text = animal.habitat

        Glide.with(holder.itemView.context)
            .load(animal.imagen)
            .into(holder.ivAnimal)

        holder.itemView.setOnClickListener {
            onClick(animal)
        }
    }

    override fun getItemCount(): Int = items.size
}