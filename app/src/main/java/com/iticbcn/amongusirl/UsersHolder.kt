package com.iticbcn.amongusirl

import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class UsersHolder(
    itemView: View,
    private val onItemClick: (User) -> Unit
) : RecyclerView.ViewHolder(itemView) {

    private val llUser: LinearLayout = itemView.findViewById(R.id.ll_user)
    //private val ivImgUser: ImageView = itemView.findViewById(R.id.iv_img_user)
    private val tvUsername: TextView = itemView.findViewById(R.id.tv_username)
    private val ivImgUser: ImageView = itemView.findViewById(R.id.iv_img_user)

    fun bind(user: User) {
        // Set image.
        tvUsername.text = user.nom

        val imagenRes = when (user.color) {
            "blanc"    -> if (user.esVivo) R.drawable.blanc else R.drawable.blanc_dead
            "blau"     -> if (user.esVivo) R.drawable.blau else R.drawable.blau_dead
            "blau_cel" -> if (user.esVivo) R.drawable.blau_cel else R.drawable.blau_cel_dead
            "cyan"     -> if (user.esVivo) R.drawable.cyan else R.drawable.cyan_dead
            "groc"     -> if (user.esVivo) R.drawable.groc else R.drawable.groc_dead
            "lila"     -> if (user.esVivo) R.drawable.lila else R.drawable.lila_dead
            "marro"    -> if (user.esVivo) R.drawable.marro else R.drawable.marro_dead
            "negre"    -> if (user.esVivo) R.drawable.negre else R.drawable.negre_dead
            "rosa"     -> if (user.esVivo) R.drawable.rosa else R.drawable.rosa_dead
            "tronja"   -> if (user.esVivo) R.drawable.tronja else R.drawable.tronja_dead
            "verd"     -> if (user.esVivo) R.drawable.verd else R.drawable.verd_dead
            "vermell"  -> if (user.esVivo) R.drawable.vermell else R.drawable.vermell_dead
            else       -> if (user.esVivo) R.drawable.vermell else R.drawable.vermell_dead
        }
        ivImgUser.setImageResource(imagenRes)

        initListenners(user)
    }

    private fun initListenners(user: User) {
        if (user.esVivo) {
            // Si está vivo: Habilitamos el clic y lo mostramos normal
            llUser.isEnabled = true
            llUser.alpha = 1.0f // Opacidad al 100%
            llUser.setOnClickListener {
                onItemClick(user)
            }
        } else {
            // Si está muerto: Deshabilitamos el clic y lo ponemos semitransparente
            llUser.isEnabled = false
            llUser.alpha = 0.5f // Opacidad al 50% (efecto apagado)
            llUser.setOnClickListener(null) // Quitamos la acción del clic
        }
    }
}