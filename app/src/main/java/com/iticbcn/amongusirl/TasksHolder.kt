package com.iticbcn.amongusirl

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TasksHolder(
    itemView: View,
) : RecyclerView.ViewHolder(itemView) {

    private val tvTask: TextView = itemView.findViewById(R.id.tvTask)

    /**
     * Actualitza les vistes de la fila amb les dades de MyItem
     * i configura els listeners d'esdeveniments.
     */
    fun bind(text: String) {
        tvTask.text = text
    }
}