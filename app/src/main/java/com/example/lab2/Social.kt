package com.example.lab2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Social : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_social)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Navigate to ExplorePage on explore2 image click
        val exploreImage = findViewById<ImageView>(R.id.imageView53)
        exploreImage.setOnClickListener {
            Log.d("Home", "Explore image clicked")
            Toast.makeText(this, "Navigating to Explore Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Explore::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to ExplorePage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to home on chat image click
        val homeImage = findViewById<ImageView>(R.id.imageView52)
        homeImage.setOnClickListener {
            Log.d("Home", "Chat image clicked")
            Toast.makeText(this, "Navigating to Social Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Home::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to SocialPage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to ProfilePage on profile image click
        val profileImage = findViewById<ImageView>(R.id.imageView55)
        profileImage.setOnClickListener {
            Log.d("Home", "Profile image clicked")
            Toast.makeText(this, "Navigating to Profile Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Profile::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to ProfilePage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}