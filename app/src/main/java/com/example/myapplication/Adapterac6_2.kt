package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class Adapterac6_2(
    private val list: List<Modelac6_2>,
    private val onItemSelected: (Modelac6_2) -> Unit
) : RecyclerView.Adapter<Adapterac6_2.ViewHolder>() {
    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon1 = itemView.findViewById<ImageView>(R.id.icon1)
//        val parentItem = itemView.findViewById<View>(R.id.parentItem)
        val cardView = itemView.findViewById<MaterialCardView>(R.id.cardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.recycleview2_ac6, parent, false)
        return ViewHolder(view)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.icon1.setImageResource(item.anh)
        if (item.isSelected) {
            holder.cardView.strokeColor = ContextCompat.getColor(holder.itemView.context, R.color.MAUXANH)
        }else{
            holder.cardView.strokeColor = ContextCompat.getColor(holder.itemView.context, R.color.KHONGMAU)
        }
        holder.cardView.setOnClickListener {
            list.forEach { it.isSelected = false }
            item.isSelected = true
            notifyDataSetChanged()
            onItemSelected(item)
        }
    }
    override fun getItemCount(): Int = list.size
}

