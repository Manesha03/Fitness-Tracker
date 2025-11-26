package com.example.lab2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import kotlin.jvm.java

class Onboard1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_onboard1)
            Log.d("Onboard1", "Layout set successfully")

            val mainView = findViewById<ConstraintLayout>(R.id.main)
            if (mainView == null) {
                Log.e("Onboard1", "Main view is null")
                Toast.makeText(this, "Error: Main view not found", Toast.LENGTH_LONG).show()
                return
            }

            ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }

            val nextBtn = findViewById<Button>(R.id.btnNext)
            nextBtn.setOnClickListener {
                val intent = Intent(this, Onboard2::class.java)
                startActivity(intent)
            }
        } catch (e: Exception) {
            Log.e("Onboard1", "Error in onCreate: ${e.message}")
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}