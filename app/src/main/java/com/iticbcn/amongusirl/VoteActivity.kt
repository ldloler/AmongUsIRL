package com.iticbcn.amongusirl

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.iticbcn.amongusirl.databinding.ActivityVoteBinding
import kotlinx.coroutines.launch

class VoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVoteBinding
    private val viewModel: VoteViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: UsersAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUi()
        initListenners()
        initObservers()

        // Bloqueo el uso de ir a la pagina anterior.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {}
        })
    }

    private fun initUi() {
        initRecycler()
        binding.llPlayersList.visibility = View.VISIBLE
        binding.llUserConfirm.visibility = View.INVISIBLE
    }

    private fun initRecycler() {
        recyclerView = binding.rvUsersList

        recyclerView.layoutManager = LinearLayoutManager(this)

        /*val users: Array<User> = */
        val jugadors = intent.getParcelableArrayListExtra<User>("jugadors") ?: arrayListOf()
        Log.d("users_RBActivity", jugadors.toString())
        adapter = UsersAdapter(
            items = jugadors,
            onItemClick = { username: User ->
                val imagenRes = when (username.color) {
                    "blanc" -> if (username.esVivo) R.drawable.blanc else R.drawable.blanc_dead
                    "blau" -> if (username.esVivo) R.drawable.blau else R.drawable.blau_dead
                    "blau_cel" -> if (username.esVivo) R.drawable.blau_cel else R.drawable.blau_cel_dead
                    "cyan" -> if (username.esVivo) R.drawable.cyan else R.drawable.cyan_dead
                    "groc" -> if (username.esVivo) R.drawable.groc else R.drawable.groc_dead
                    "lila" -> if (username.esVivo) R.drawable.lila else R.drawable.lila_dead
                    "marro" -> if (username.esVivo) R.drawable.marro else R.drawable.marro_dead
                    "negre" -> if (username.esVivo) R.drawable.negre else R.drawable.negre_dead
                    "rosa" -> if (username.esVivo) R.drawable.rosa else R.drawable.rosa_dead
                    "tronja" -> if (username.esVivo) R.drawable.tronja else R.drawable.tronja_dead
                    "verd" -> if (username.esVivo) R.drawable.verd else R.drawable.verd_dead
                    "vermell" -> if (username.esVivo) R.drawable.vermell else R.drawable.vermell_dead
                    else -> if (username.esVivo) R.drawable.vermell else R.drawable.vermell_dead
                }
                binding.vUservoted.tvUsername.text = username.nom
                binding.vUservoted.ivImgUser.setImageResource(imagenRes)
                binding.llPlayersList.visibility = View.INVISIBLE
                binding.llUserConfirm.visibility = View.VISIBLE
            }
        )

        recyclerView.adapter = adapter
    }

    private fun initListenners() {
        binding.btnAccept.setOnClickListener {
            viewModel.enviarAccioVote(
                Partida.id,
                PlayerInfo.name,
                vote = binding.vUservoted.tvUsername.text.toString()
            )
            binding.btnAccept.visibility = View.INVISIBLE
            binding.btnDeny.visibility = View.INVISIBLE
        }

        binding.btnDeny.setOnClickListener {
            binding.llUserConfirm.visibility = View.INVISIBLE
            binding.llPlayersList.visibility = View.VISIBLE
        }

        binding.tvNoVotar.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("No votar")
                .setMessage("Estas segur que NO vols votar?")
                .setNeutralButton("Cancel·lar") { dialog, which ->
                    // Usuari cancela, no fem res.
                }
                .setPositiveButton("Si") { dialog, which ->
                    binding.llUserConfirm.visibility = View.INVISIBLE
                    binding.llPlayersList.visibility = View.INVISIBLE

                    viewModel.enviarAccioVote(
                        Partida.id,
                        PlayerInfo.name,
                        vote = "no_votar"
                    )
                }
                .show()
        }
    }

    private fun initObservers() {
        lifecycleScope.launch {
            viewModel.voteResult.collect { resposta ->
                val (status, msg) = resposta
                if (status) {
                    if (msg == "finish") {
                        finish()
                    }
                }
            }
        }

        lifecycleScope.launch {
            viewModel.finalPartidaResult.collect { (status, msg) ->
                if (status) {
                    finish()
                }
            }
        }
    }
}