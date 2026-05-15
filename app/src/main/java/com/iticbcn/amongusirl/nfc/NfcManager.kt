package com.iticbcn.amongusirl.nfc

import android.app.Activity
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.nfc.tech.IsoDep
import android.util.Log

object NfcManager {

    private val SELECT_APDU = byteArrayOf(
        0x00.toByte(), 0xA4.toByte(), 0x04.toByte(), 0x00.toByte(), 0x07.toByte(), 
        0xF0.toByte(), 0x01.toByte(), 0x02.toByte(), 0x03.toByte(), 0x04.toByte(), 0x05.toByte(), 0x06.toByte()
    )

    fun startSending(uid: String) {
        MyNfcService.dataToShare = uid
    }

    fun startReceiving(activity: Activity, onDataReceived: (String) -> Unit) {
        val nfcAdapter = NfcAdapter.getDefaultAdapter(activity)
        nfcAdapter?.enableReaderMode(activity, { tag: Tag ->
            var uidReceived: String? = null
            
            // 1. Intentamos leer vía HCE (el UID de nuestra app compartida por otro móvil)
            val isoDep = IsoDep.get(tag)
            if (isoDep != null) {
                try {
                    isoDep.connect()
                    val response = isoDep.transceive(SELECT_APDU)
                    if (response.size >= 2 && response[response.size - 2] == 0x90.toByte() && response[response.size - 1] == 0x00.toByte()) {
                        val payload = response.sliceArray(0 until response.size - 2)
                        uidReceived = String(payload)
                    }
                } catch (e: Exception) {
                    Log.e("NFC", "Error lectura HCE", e)
                } finally {
                    try { isoDep.close() } catch (e: Exception) {}
                }
            }
            
            // 2. Si no es un dispositivo HCE con nuestra App, usamos el ID físico del tag/chip
            if (uidReceived == null) {
                uidReceived = tag.id.joinToString("") { "%02x".format(it) }
            }
            
            onDataReceived(uidReceived)
            
        }, NfcAdapter.FLAG_READER_NFC_A or NfcAdapter.FLAG_READER_SKIP_NDEF_CHECK, null)
    }

    fun stopReceiving(activity: Activity) {
        NfcAdapter.getDefaultAdapter(activity)?.disableReaderMode(activity)
    }
}