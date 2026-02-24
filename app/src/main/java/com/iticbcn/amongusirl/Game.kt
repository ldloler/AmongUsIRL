package com.iticbcn.amongusirl

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.iticbcn.amongusirl.databinding.ActivityGameBinding

class Game : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUi()
        initListeners()
        initObservers()
    }

    private fun initObservers() {
        Log.d("initObservers", "Not yet inplemented")
    }

    private fun initListeners() {
        Log.d("initListeners", "Not yet inplemented")
    }

    private fun initUi() {
        val llistaTasks = listOf(
            "Storage: Fix Wiring (0/3)",
            "Admin: Swipe Card",
            "MedBay: Inspect Sample",
            "Storage: Fuel Engines (0/2)",
            "O2: Clean Filter",
            "Navigation: Download Data (0/2)"
        )

        binding.rvTesklist.layoutManager = LinearLayoutManager(this)

        val adapter = GameAdapter(llistaTasks)

        binding.rvTesklist.adapter = adapter
    }
}