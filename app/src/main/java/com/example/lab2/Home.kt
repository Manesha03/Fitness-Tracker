package com.example.lab2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Navigate to StepPage on step image click
        val stepImage = findViewById<ImageView>(R.id.imageView16)
        stepImage.setOnClickListener {
            Log.d("Home", "Step image clicked")
            Toast.makeText(this, "Navigating to Step Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Step::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to StepPage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to CardioPage on cardio image click
        val cardioImage = findViewById<ImageView>(R.id.imageView17)
        cardioImage.setOnClickListener {
            Log.d("Home", "Cardio image clicked")
            Toast.makeText(this, "Navigating to Cardio Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Cardio::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to CardioPage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to StrengthPage on strength image click
        val strengthImage = findViewById<ImageView>(R.id.imageView18)
        strengthImage.setOnClickListener {
            Log.d("Home", "Strength image clicked")
            Toast.makeText(this, "Navigating to Strength Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Strength::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to StrengthPage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to ChallengePage on Plan Something text click
        val planSomethingText = findViewById<TextView>(R.id.textView23)
        planSomethingText.setOnClickListener {
            Log.d("Home", "Plan Something text clicked")
            Toast.makeText(this, "Navigating to Challenge Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Challenge::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to ChallengePage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to ExplorePage on explore2 image click
        val exploreImage = findViewById<ImageView>(R.id.imageView13)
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

        // Navigate to SocialPage on chat image click
        val chatImage = findViewById<ImageView>(R.id.imageView14)
        chatImage.setOnClickListener {
            Log.d("Home", "Chat image clicked")
            Toast.makeText(this, "Navigating to Social Page", Toast.LENGTH_SHORT).show()
            try {
                val intent = Intent(this, Social::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Log.e("Home", "Error navigating to SocialPage: ${e.message}")
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to ProfilePage on profile image click
        val profileImage = findViewById<ImageView>(R.id.imageView15)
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