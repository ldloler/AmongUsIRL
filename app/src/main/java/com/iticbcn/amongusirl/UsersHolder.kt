package com.iticbcn.amongusirl

import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class UsersHolder(
    itemView: View,
    private val onItemClick: (String) -> Unit
) : RecyclerView.ViewHolder(itemView) {

    private val llUser: LinearLayout = itemView.findViewById(R.id.ll_user)
    //private val ivImgUser: ImageView = itemView.findViewById(R.id.iv_img_user)
    private val tvUsername: TextView = itemView.findViewById(R.id.tv_username)

    fun bind(user: String) {
        // Set image.
        tvUsername.text = user

        initListenners(user)
    }

    private fun initListenners(user: String) {
        llUser.setOnClickListener {
            onItemClick(user)
        }
    }
}