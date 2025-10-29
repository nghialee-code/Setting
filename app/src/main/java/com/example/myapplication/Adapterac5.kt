package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class Adapterac5(
    private val ringtone: List<Modelac5>,
    private val onItemSelected: (Modelac5) -> Unit
) : RecyclerView.Adapter<Adapterac5.RingtoneViewHolder>() {

    inner class RingtoneViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name2 = itemView.findViewById<TextView>(R.id.text2)
        val name1 = itemView.findViewById<TextView>(R.id.text1)
        val radio = itemView.findViewById<RadioButton>(R.id.radioButton)
        val parentItem = itemView.findViewById<View>(R.id.parentItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RingtoneViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ringtone, parent, false)
        return RingtoneViewHolder(view)
    }

    override fun onBindViewHolder(holder: RingtoneViewHolder, position: Int) {
        val item = ringtone[position]
        holder.name1.text = item.name1
        holder.name2.text = "Default Sound 1 Audio"

        if (item.isSelected){
            holder.radio.isChecked = true
            holder.parentItem.setBackgroundResource(R.drawable.phong_vien)
            holder.name1.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.MAUXANH))
            holder.name2.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.MAUXANH))

        }else{
            holder.radio.isChecked = false
            holder.parentItem.setBackgroundResource(R.drawable.backgroundbotron)
            holder.name1.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
            holder.name2.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
        }

        holder.itemView.setOnClickListener {
            ringtone.forEach { it.isSelected = false }
            item.isSelected = true
            notifyDataSetChanged()
            onItemSelected(item)
        }
    }

    override fun getItemCount(): Int = ringtone.size
}