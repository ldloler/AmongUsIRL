package com.iticbcn.amongusirl

data class PlayerInfo(
    val nom: String,
    val uid: String
)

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