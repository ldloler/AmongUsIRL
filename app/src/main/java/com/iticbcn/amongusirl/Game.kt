package com.iticbcn.amongusirl

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.iticbcn.amongusirl.databinding.ActivityGameBinding

class Game : AppCompatActivity() {

    private var binding: ActivityGameBinding = ActivityGameBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        initUi()
        initListeners()
        initObservers()
    }

    private fun initObservers() {
        TODO("Not yet implemented")
    }

    private fun initListeners() {
        TODO("Not yet implemented")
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

        binding.llTaskList.removeAllViews()

        for (tarea in llistaTasks) {
            val viewTarea =
                layoutInflater.inflate(R.layout.task_item, binding.llTaskList, false) as TextView

            viewTarea.text = tarea

            binding.llTaskList.addView(viewTarea)
        }
    }
}