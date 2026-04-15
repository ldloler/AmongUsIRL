package com.iticbcn.amongusirl

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.iticbcn.amongusirl.databinding.ActivityLobyBinding
import com.iticbcn.amongusirl.databinding.ActivityVoteBinding

class VoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVoteBinding
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: UsersAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUi()
        initListenners()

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

        // Get usernames from api
        val users = arrayListOf<String>("Marc", "Gerard", "Helencata", "Fernandito", "Justinbir")

        adapter = UsersAdapter(
            items = users,
            onItemClick = { username: String ->
                binding.vUservoted.tvUsername.text = username
                binding.llPlayersList.visibility = View.INVISIBLE
                binding.llUserConfirm.visibility = View.VISIBLE
            }
        )

        recyclerView.adapter = adapter
    }

    private fun initListenners() {
        binding.btnAccept.setOnClickListener {
            Toast.makeText(
                this,
                "accept",
                Toast.LENGTH_SHORT
            ).show()

            // TODO: Send vote to api
            binding.btnAccept.visibility = View.INVISIBLE
            binding.btnDeny.visibility = View.INVISIBLE
        }

        binding.btnDeny.setOnClickListener {
            Toast.makeText(
                this,
                "deny",
                Toast.LENGTH_SHORT
            ).show()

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

                    // TODO: Send vote to api
                }
                .show()
        }
    }
}