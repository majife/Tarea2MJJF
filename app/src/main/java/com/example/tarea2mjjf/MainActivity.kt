package com.example.tarea2mjjf

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        val lista = listOf(
            Pikmin(getString(R.string.blue_pikmin), R.drawable.blue_pikmin),
            Pikmin(getString(R.string.glow_pikmin), R.drawable.glow_pikmin),
            Pikmin(getString(R.string.ice_pikmin), R.drawable.ice_pikmin),
            Pikmin(getString(R.string.purple_pikmin), R.drawable.purple_pikmin),
            Pikmin(getString(R.string.red_pikmin), R.drawable.red_pikmin),
            Pikmin(getString(R.string.rock_pikmin), R.drawable.rock_pikmin),
            Pikmin(getString(R.string.white_pikmin), R.drawable.white_pikmin),
            Pikmin(getString(R.string.winged_pikmin), R.drawable.winged_pikmin),
            Pikmin(getString(R.string.yellow_pikmin), R.drawable.yellow_pikmin),
        )

    }
}