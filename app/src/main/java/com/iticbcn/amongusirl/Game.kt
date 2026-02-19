package com.iticbcn.amongusirl

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.iticbcn.amongusirl.databinding.ActivityGameBinding

class Game : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        binding = ActivityGameBinding.inflate(layoutInflater)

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

        binding.llTaskList.removeAllViews()

        for (tarea in llistaTasks) {
            val viewTarea =
                layoutInflater.inflate(R.layout.task_item, binding.llTaskList, false) as TextView

            viewTarea.text = tarea

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                50
            )
            viewTarea.layoutParams = params

            binding.llTaskList.addView(viewTarea)
        }
    }
}