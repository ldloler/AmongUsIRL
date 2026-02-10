package com.iticbcn.amongusirl

sealed class JoinState(val nom: String) {
    object Wait : JoinState("wait")
    object Joining : JoinState("joining")
    object Joined : JoinState("joined")
    object Error: JoinState("error")
}