package com.iticbcn.amongusirl

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.window.OnBackInvokedDispatcher
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.iticbcn.amongusirl.databinding.ActivityGameBinding
import kotlinx.coroutines.launch

class Game : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding
    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUi()
        initListeners()
        initObservers()

        // Bloqueo el uso de ir a la pagina anterior.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {}
        })
    }

    private fun initObservers() {
        lifecycleScope.launch {
            viewModel.reportResult.collect { resposta ->
                if (resposta.status) {
                    navigateToRBActivity(resposta.reporter, resposta.dead, resposta.jugadors)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.killResult.collect { resposta ->
                val (status, userdied, msg) = resposta

                if (status) {
                    // Si ha mort, s'activa el boto de report
                }
            }
        }

        lifecycleScope.launch {
            viewModel.emResult.collect { resposta ->
                if (resposta.status) {
                    navigateToEMActivity(resposta.reporter, resposta.jugadors)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.sabotageResult.collect { resposta ->
            }
        }
    }

    private fun navigateToRBActivity(reporter: String, dead: String, jugadors: List<User>) {
        val intent = Intent(this, RBActivity::class.java)
            .putExtra("reporter", reporter)
            .putExtra("dead", dead)
            .putParcelableArrayListExtra("jugadors", ArrayList(jugadors))
        Log.d("users", ArrayList(jugadors).toString())
        startActivity(intent)
    }

    private fun navigateToEMActivity(reporter: String, jugadors: List<User>) {
        val intent = Intent(this, EMActivity::class.java)
            .putExtra("reporter", reporter)
            .putParcelableArrayListExtra("jugadors", ArrayList(jugadors))
        Log.d("users_RBActivity", ArrayList(jugadors).toString())
        startActivity(intent)
    }

    private fun initListeners() {
        Log.d("initListeners", "Not yet inplemented")
    }

    private fun initUi() {
        binding.imgPlayer.setImageResource(when (PlayerInfo.color) {
            "blanc"    -> R.drawable.blanc
            "blau"     -> R.drawable.blau
            "blau_cel" -> R.drawable.blau_cel
            "cyan"     -> R.drawable.cyan
            "groc"     -> R.drawable.groc
            "lila"     -> R.drawable.lila
            "marro"    -> R.drawable.marro
            "negre"    -> R.drawable.negre
            "rosa"     -> R.drawable.rosa
            "tronja"   -> R.drawable.tronja
            "verd"     -> R.drawable.verd
            "vermell"  -> R.drawable.vermell
            else       -> R.drawable.vermell
        })

        binding.rvTesklist.layoutManager = LinearLayoutManager(this)

        val adapter = TasksAdapter(PlayerInfo.tasks)

        binding.rvTesklist.adapter = adapter
    }
}