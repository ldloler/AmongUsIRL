package com.iticbcn.amongusirl

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.iticbcn.amongusirl.databinding.ActivityLobyBinding
import com.iticbcn.amongusirl.nfc.MyNfcService
import kotlinx.coroutines.launch
import kotlin.math.log
import kotlin.random.Random

class LobyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLobyBinding
    private val viewModel: LobyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLobyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        viewModel.iniciarConnexio("ws://150.136.106.185:1880/ws/game")
        initUi()
        initObvservers()
        initListeners()
    }

    private fun initObvservers() {
        lifecycleScope.launch {
            viewModel.loginResult.collect { resposta ->
                val (loginOk, msg, user) = resposta

                if (loginOk) {
                    PlayerInfo.name = user[0].nom
                    PlayerInfo.color = user[0].color
                    PlayerInfo.uid = user[0].uid
                    PlayerInfo.tasks = user[0].tasks
                    PlayerInfo.esImpostor = user[0].esImpostor
                    navigateToGame()
                } else {
                    showJoinError()
                }
            }
        }
    }

    private fun initUi() {
        binding.llMsgEspera.visibility = View.INVISIBLE
    }

    private fun initListeners() {
        binding.buttonJoinLoby.setOnClickListener {
            showWaiting() // Mostrem un missatge d'espera mentres es processa la petició
            viewModel.enviarAccioLogin(
                binding.etCodi.text.toString(),
                binding.etNom.text.toString(),
                randomUid()
            )
        }
    }

    private fun randomUid(): String {
        return List(4) { Random.nextInt(0, 256) }
            .joinToString(":") { it.toString(16).padStart(2, '0').uppercase() }
    }

    private fun showJoinError() {
        // Shows connecting error to game.
        Toast.makeText(this, "No s'ha pogut connectar el loby", Toast.LENGTH_LONG).show()
        binding.llEditTexts.visibility = View.VISIBLE
        binding.llMsgEspera.visibility = View.INVISIBLE
    }

    private fun navigateToGame() {
        Partida.id = binding.etCodi.text.toString()
        val intent = Intent(this, Game::class.java)
        startActivity(intent)
        finish()
    }

    private fun showWaiting() {
        // Shows ui or change to waiting activity.
        binding.llEditTexts.visibility = View.INVISIBLE
        binding.llMsgEspera.visibility = View.VISIBLE

    }
}