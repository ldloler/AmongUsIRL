package com.iticbcn.amongusirl.nfc

import android.app.Activity
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.util.Log

object NfcManager {

    fun startSending(uid: String) {
        MyNfcService.dataToShare = uid
    }

    fun startReceiving(activity: Activity, onDataReceived: (String) -> Unit) {
        val nfcAdapter = NfcAdapter.getDefaultAdapter(activity)
        nfcAdapter?.enableReaderMode(activity, { tag: Tag ->
            onDataReceived("Jugador detectado")
        }, NfcAdapter.FLAG_READER_NFC_A or NfcAdapter.FLAG_READER_SKIP_NDEF_CHECK, null)
    }

    fun stopReceiving(activity: Activity) {
        NfcAdapter.getDefaultAdapter(activity)?.disableReaderMode(activity)
    }
}