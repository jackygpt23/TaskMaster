package com.example.taaskmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val btn = findViewById<Button>(R.id.btnGetStarted)
        btn.setOnClickListener {
            startActivity(Intent(this, WidgetsActivity::class.java))
        }
    }
}
