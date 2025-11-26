package com.example.lab2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ForgotPW : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgot_pw)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val resetButton = findViewById<Button>(R.id.resetPasswordButton)
        resetButton.setOnClickListener {
            Log.d("ForgotPW", "Reset Password button clicked")
            Toast.makeText(this, "Navigating to Verify Account", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, VerifyAccount::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("ForgotPW", "Error navigating to VerifyAccount: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}