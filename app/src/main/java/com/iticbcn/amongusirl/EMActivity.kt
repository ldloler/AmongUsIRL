package com.iticbcn.amongusirl

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.iticbcn.amongusirl.databinding.ActivityAlertaBinding

class EMActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAlertaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAlertaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initui()

        // Bloqueo el uso de ir a la pagina anterior.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {}
        })
    }

    private fun initui() {
        binding.icon.setImageResource(R.drawable.boton_emergencia)
        binding.title.text = "Reunió d'emergència"
    }
}