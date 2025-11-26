package com.example.lab2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class StepGoal : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_step_goal)

        // Apply system insets (kept from your template)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Back Arrow → HomeActivity
        val backArrow: ImageView = findViewById(R.id.ivBack)
        backArrow.setOnClickListener {
            val intent = Intent(this, Step::class.java)
            startActivity(intent)
        }

        // Navigate to profile
        val addButton = findViewById<Button>(R.id.button4)
        addButton.setOnClickListener {
            val intent = Intent(this, Step::class.java)
            startActivity(intent)
        }

    }
}
