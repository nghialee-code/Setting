package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class Adapterac6(
    private val list: List<Modelac6>,
    private val onItemSelected: (Modelac6) -> Unit
) : RecyclerView.Adapter<Adapterac6.ViewHolder>() {
    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val text1 = itemView.findViewById<TextView>(R.id.text1)
        val parentItem = itemView.findViewById<View>(R.id.parentItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.recycleview1_ac6, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.text1.text = item.text
        if (item.isSelected) {
            holder.parentItem.setBackgroundResource(R.drawable.phongxanh_ac6)
            holder.text1.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.MAUDEN
                )
            )

        } else {
            holder.parentItem.setBackgroundResource(R.drawable.phongden_ac6)
            holder.text1.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.white
                )
            )
        }
        holder.parentItem.setOnClickListener {
            list.forEach { it.isSelected = false }
            item.isSelected = true
            notifyDataSetChanged()
            onItemSelected(item)
        }

    }

    override fun getItemCount(): Int = list.size
}



