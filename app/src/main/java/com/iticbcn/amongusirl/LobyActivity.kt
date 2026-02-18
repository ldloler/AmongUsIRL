package com.iticbcn.amongusirl

import android.content.Intent
import android.opengl.Visibility
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.iticbcn.amongusirl.databinding.ActivityLobyBinding
import kotlinx.coroutines.launch

class LobyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLobyBinding
    private val viewModel: LobyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLobyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initUi()
        initListeners()
        initObservers()
    }

    private fun initUi() {
        binding.llMsgEspera.visibility = View.INVISIBLE
    }

    private fun initObservers() {
        viewModel.state.observe(this) { estat ->
            when (estat) {
                JoinState.Error -> showJoinError()
                JoinState.Joined -> navigateToGame()
                JoinState.Joining -> showWaiting()
                JoinState.Wait -> null
            }
        }
    }

    private fun initListeners() {
        binding.buttonJoinLoby.setOnClickListener {
            lifecycleScope.launch {
                viewModel.join(binding.etCodi.text.toString(), binding.etNom.text.toString())
            }
        }
    }

    private fun showJoinError() {
        // Shows connecting error to game.
        Toast.makeText(this, "No s'ha pogut connectar el loby", Toast.LENGTH_LONG).show()
    }

    private fun navigateToGame() {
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