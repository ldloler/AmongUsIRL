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
    fun bind(tarea: Tarea) {
        tvTask.text = tarea.descripcio
        tvTask.setTextColor(if (tarea.isFinished) 0xFF00FF00.toInt() else 0xFFFFFFFF.toInt())
    }
}