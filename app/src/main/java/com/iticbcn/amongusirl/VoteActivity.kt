package com.iticbcn.amongusirl

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.iticbcn.amongusirl.databinding.ActivityLobyBinding
import com.iticbcn.amongusirl.databinding.ActivityVoteBinding

class VoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVoteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAccept.setOnClickListener {
            Toast.makeText(
                this,
                "accept",
                Toast.LENGTH_SHORT
            )
        }

        binding.btnDeny.setOnClickListener {
            Toast.makeText(
                this,
                "deny",
                Toast.LENGTH_SHORT
            )
        }
    }
}