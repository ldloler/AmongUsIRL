package com.iticbcn.amongusirl.nfc

import android.nfc.cardemulation.HostApduService
import android.os.Bundle

class MyNfcService : HostApduService() {

    companion object {
        var dataToShare: String = "NoData"
        private val SELECT_APDU = byteArrayOf(0x00.toByte(), 0xA4.toByte(), 0x04.toByte(), 0x00.toByte(), 0x07.toByte(), 0xF0.toByte(), 0x01.toByte(), 0x02.toByte(), 0x03.toByte(), 0x04.toByte(), 0x05.toByte(), 0x06.toByte())
        private val SELECT_OK = byteArrayOf(0x90.toByte(), 0x00.toByte())
    }

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        if (commandApdu == null) return byteArrayOf(0x6F.toByte(), 0x00.toByte())

        return if (commandApdu.contentEquals(SELECT_APDU)) {
            val response = dataToShare.toByteArray()
            response + SELECT_OK
        } else {
            byteArrayOf(0x6F.toByte(), 0x00.toByte())
        }
    }

    override fun onDeactivated(reason: Int) {}
}