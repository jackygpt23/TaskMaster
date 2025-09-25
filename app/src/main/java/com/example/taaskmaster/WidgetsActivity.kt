package com.example.taaskmaster

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

private val kotlin.Unit.spinnerSample: Int
    get() {
        TODO()
    }

class WidgetsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_widgets)

        val spinner = findViewById<Spinner>(R.id.spinnerSample)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf("Personal", "Trabajo", "Estudio"))
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        val progress = findViewById<ProgressBar>(R.id.progressBar)
        val btnIncrease = findViewById<Button>(R.id.btnIncrease)
        btnIncrease.setOnClickListener {
            val p = (progress.progress + 10).coerceAtMost(progress.max)
            progress.progress = p
        }
    }
}
