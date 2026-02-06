package com.iticbcn.amongusirl

import android.os.Bundle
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

        initListeners()
        initObservers()
    }

    private fun initObservers() {
        viewModel.state.observe(this) { state ->
            when (state) {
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
        Toast.makeText(this, "No s'ha pogut connectar el loby", Toast.LENGTH_LONG).show()
    }

    private fun navigateToGame() {
        // TODO: Navigate to next activity
    }

    private fun showWaiting() {
        // TODO: show ui or change to waiting activity.
    }
}