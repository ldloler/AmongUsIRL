package com.iticbcn.amongusirl

data class ServerResponse(
    val id: Int,
    val status: Boolean,
    val userdied: Boolean,
    val reporter: String,
    val dead: String,
    val msg: String,
    val jugadors: List<User>
)