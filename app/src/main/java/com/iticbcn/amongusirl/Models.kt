package com.iticbcn.amongusirl

import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    var nom: String,
    var uid: String,
    var esVivo: Boolean,
    var color: String,
    var esImpostor: Boolean,
    var tasks: List<Tarea> = mutableListOf()
): Parcelable

data class ActionMessage(
    val partidaId: String,
    val id: Int,
    val name: String? = null,
    val jugador: User? = null,
    val reporter: String? = null,
    val task: String? = null,
    val dead: String? = null,
    val type: String? = null,
    val vote: String? = null
)