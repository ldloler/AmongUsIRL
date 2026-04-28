package com.iticbcn.amongusirl

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.iticbcn.amongusirl.databinding.ActivityAlertaBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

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

        lifecycleScope.launch {
            delay(20000)
            navigateToVote()
        }
    }

    private fun navigateToVote() {
        // 1. Extraemos los datos del Intent que LLEGÓ (el de la Activity)
        val reporterOriginal = intent.getStringExtra("reporter")

        // Leemos la lista compatible con Android 13+
        val jugadorsOriginals = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableArrayListExtra("jugadors", User::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableArrayListExtra<User>("jugadors")
        }

        Log.d("users_RBActivity", "Lista recibida: $jugadorsOriginals")

        // 2. Creamos el Intent que va a SALIR hacia VoteActivity
        val intentHaciaVote = Intent(this, VoteActivity::class.java)

        // 3. Metemos los datos en el NUEVO Intent
        intentHaciaVote.putExtra("reporter", reporterOriginal)

        if (jugadorsOriginals != null) {
            // MUY IMPORTANTE: Asegúrate de que usamos 'intentHaciaVote'
            intentHaciaVote.putParcelableArrayListExtra("jugadors", jugadorsOriginals)
        }

        // 4. Arrancamos LA NUEVA actividad con EL NUEVO Intent
        startActivity(intentHaciaVote)
        finish()
    }

    private fun initui() {
        binding.icon.setImageResource(R.drawable.boton_emergencia)
        binding.title.text = "Reunió d'emergència"
    }
}