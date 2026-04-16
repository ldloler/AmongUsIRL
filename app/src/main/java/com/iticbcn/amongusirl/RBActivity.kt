package com.iticbcn.amongusirl

import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.iticbcn.amongusirl.databinding.ActivityAlertaBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class RBActivity: AppCompatActivity() {
    private lateinit var binding: ActivityAlertaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAlertaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dead: String? = intent.getStringExtra("dead")
        initui(dead)

        // Bloqueo el uso de ir a la pagina anterior.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {}
        })

        // Esperar 20 segundos para poder votar.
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

    private fun initui(dead: String?) {
        val imagenRes = when (dead) {
            "blanc"    -> R.drawable.blanc_dead
            "blau"     -> R.drawable.blau_dead
            "blau_cel" -> R.drawable.blau_cel_dead
            "cyan"     -> R.drawable.cyan_dead
            "groc"     -> R.drawable.groc_dead
            "lila"     -> R.drawable.lila_dead
            "marro"    -> R.drawable.marro_dead
            "negre"    -> R.drawable.negre_dead
            "rosa"     -> R.drawable.rosa_dead
            "tronja"   -> R.drawable.tronja_dead
            "verd"     -> R.drawable.verd_dead
            "vermell"  -> R.drawable.vermell_dead
            else       -> R.drawable.vermell_dead
        }

        binding.icon.setImageResource(imagenRes)
        binding.title.text = "Cadaver reportat"
        binding.title.setTextColor(Color.RED)
    }
}