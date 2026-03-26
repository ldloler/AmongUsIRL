package com.iticbcn.amongusirl

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.iticbcn.amongusirl.databinding.ActivityAlertaBinding

class RBActivity: AppCompatActivity() {
    private lateinit var binding: ActivityAlertaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAlertaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initui()
    }

    private fun initui() {
        binding.icon.setImageResource(R.drawable.boton_emergencia)
        binding.title.text = "Cadaver reportat"
        binding.title.setTextColor(Color.RED)
    }
}