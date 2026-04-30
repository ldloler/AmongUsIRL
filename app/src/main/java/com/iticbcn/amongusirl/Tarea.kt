package com.iticbcn.amongusirl

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Tarea (
    var descripcio: String,
    val isFinished: Boolean
): Parcelable