package com.example.voicelist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Adaptador sencillo que gestiona una lista mutable de strings
class VoiceAdapter(val items: MutableList<String>) : RecyclerView.Adapter<VoiceAdapter.VoiceVH>() {

    class VoiceVH(view: View) : RecyclerView.ViewHolder(view) {
        val text: TextView = view.findViewById(R.id.voiceText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VoiceVH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_voice, parent, false)
        return VoiceVH(view)
    }

    override fun onBindViewHolder(holder: VoiceVH, position: Int) {
        holder.text.text = items[position]
    }

    override fun getItemCount(): Int = items.size

    // Agrega un item al inicio de la lista
    fun addItem(text: String) {
        items.add(0, text)
        notifyItemInserted(0)
    }

    // Elimina un item en la posición indicada
    fun removeAt(position: Int) {
        if (position in items.indices) {
            items.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}
