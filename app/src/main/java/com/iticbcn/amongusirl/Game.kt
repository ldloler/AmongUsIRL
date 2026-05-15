package com.iticbcn.amongusirl

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.iticbcn.amongusirl.databinding.ActivityGameBinding
import com.iticbcn.amongusirl.nfc.NfcManager
import kotlinx.coroutines.launch

class Game : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding
    private val viewModel: GameViewModel by viewModels()
    private lateinit var gestureDetector: GestureDetector
    private var isFrontVisible = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUi()
        initListeners()
        initObservers()

        NfcManager.startSending(PlayerInfo.uid)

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
            viewModel.killResult.collect { (status, userdied, msg) ->
                if (status && userdied) {
                    binding.btnReport.setImageResource(R.drawable.report_bw)
                    binding.btnReport.setOnClickListener(null)
                    binding.btnReport.isEnabled = false
                    binding.btnReport.isClickable = false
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

        lifecycleScope.launch {
            viewModel.finalPartidaResult.collect { (status, msg) ->
                if (status) {
                    MaterialAlertDialogBuilder(this@Game)
                        .setTitle("S'ha acavat la partida")
                        .setMessage(msg)
                        .setCancelable(false)
                        .setNegativeButton("Sortir") { dialog, _ ->
                            finish()
                        }
                        .show()
                }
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
        gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onFling(e1: MotionEvent?, e2: MotionEvent, velocityX: Float, velocityY: Float): Boolean {
                if (e1 != null && Math.abs(e1.x - e2.x) > 100) {
                    if (PlayerInfo.esImpostor) {
                        flipCard()
                    }
                    return true
                }
                return false
            }
        })

        binding.cardContainer.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            true
        }

        binding.btnFlipBack.setOnClickListener {
            flipCard()
        }

        binding.btnKill.setOnClickListener {
            NfcManager.startReceiving(this) { uidVictima ->
                runOnUiThread {
                    viewModel.enviarAccioKill(Partida.id, PlayerInfo.name, uidVictima)
                    Toast.makeText(this, "UID Detectado: $uidVictima", Toast.LENGTH_SHORT).show()
                    NfcManager.stopReceiving(this)
                }
            }
        }

        binding.btnReport.setOnClickListener {
            NfcManager.startReceiving(this) { uidCuerpo ->
                runOnUiThread {
                    viewModel.enviarAccioReport(Partida.id, PlayerInfo.name, uidCuerpo)
                    Toast.makeText(this, "Cuerpo detectado: $uidCuerpo", Toast.LENGTH_SHORT).show()
                    NfcManager.stopReceiving(this)
                }
            }
        }
        
        binding.btnSabotage.setOnClickListener {
            Log.d("Game", "Sabotage clicked")
        }
    }

    private fun flipCard() {
        val visibleView = if (isFrontVisible) binding.cardFront else binding.cardBack
        val invisibleView = if (isFrontVisible) binding.cardBack else binding.cardFront

        visibleView.animate().rotationY(if (isFrontVisible) 90f else -90f).setDuration(250).withEndAction {
            visibleView.isVisible = false
            invisibleView.isVisible = true
            invisibleView.rotationY = if (isFrontVisible) -90f else 90f
            invisibleView.animate().rotationY(0f).setDuration(250).start()
            isFrontVisible = !isFrontVisible
        }.start()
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

        val distance = 8000
        val scale = resources.displayMetrics.density * distance
        binding.cardFront.cameraDistance = scale
        binding.cardBack.cameraDistance = scale
    }

    override fun onPause() {
        super.onPause()
        NfcManager.stopReceiving(this)
    }
}