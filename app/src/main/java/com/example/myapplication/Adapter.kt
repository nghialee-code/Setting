package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class Adapter(
    private val languages: List<Model>,
    private val onItemSelected: (Model) -> Unit
) : RecyclerView.Adapter<Adapter.LanguageViewHolder>() {

    inner class LanguageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val flag = itemView.findViewById<ImageView>(R.id.imgFlag)
        val name = itemView.findViewById<TextView>(R.id.txtLanguage)
        val radio = itemView.findViewById<RadioButton>(R.id.radioButton)
        val parentItem = itemView.findViewById<View>(R.id.parentItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LanguageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_language, parent, false)
        return LanguageViewHolder(view)
    }

    override fun onBindViewHolder(holder: LanguageViewHolder, position: Int) {
        val item = languages[position]
        holder.flag.setImageResource(item.flagResId)
        holder.name.text = item.name

        if (item.isSelected){
            holder.radio.isChecked = true
            holder.parentItem.setBackgroundResource(R.drawable.phong_vien)
            holder.name.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.MAUXANH))

        }else{
            holder.radio.isChecked = false
            holder.parentItem.setBackgroundResource(R.drawable.backgroundbotron)
            holder.name.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
        }

        holder.itemView.setOnClickListener {
            languages.forEach { it.isSelected = false }
            item.isSelected = true
            notifyDataSetChanged()
            onItemSelected(item)
        }
    }

    override fun getItemCount(): Int = languages.size
}
