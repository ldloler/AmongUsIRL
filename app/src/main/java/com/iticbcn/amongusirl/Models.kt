package com.iticbcn.amongusirl

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class PlayerInfo(
    val nom: String,
    val uid: String
)

@Parcelize
data class User(
    var nom: String,
    var uid: String,
    var esVivo: Boolean,
    var color: String
): Parcelable

data class ActionMessage(
    val partidaId: String,
    val id: Int,
    val name: String? = null,
    val jugador: PlayerInfo? = null,
    val reporter: String? = null,
    val task: String? = null,
    val dead: String? = null,
    val type: String? = null,
    val vote: String? = null
)