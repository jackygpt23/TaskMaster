package com.example.taaskmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.taskmaster.DetalleActivity

class ConstraintExampleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_constraint_example) // tu layout aquí

        val btn = findViewById<Button>(R.id.btnAccion)
        btn.setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java)
            startActivity(intent)
        }
    }
}

