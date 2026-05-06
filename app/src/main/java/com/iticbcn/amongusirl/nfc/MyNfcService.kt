package com.iticbcn.amongusirl.nfc

import android.nfc.cardemulation.HostApduService
import android.os.Bundle

class MyNfcService : HostApduService() {

    companion object {
        var dataToShare: String = "NoData"
    }

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        return dataToShare.toByteArray()
    }

    override fun onDeactivated(reason: Int) {
    }
}