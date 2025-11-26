package com.example.lab2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Setting : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_setting)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Back Arrow → Profile
        val backArrow: ImageView = findViewById(R.id.ivBack2)
        backArrow.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }

        // Account → Account
        val accountOption: LinearLayout = findViewById(R.id.accountOption)
        accountOption.setOnClickListener {
            val intent = Intent(this, Account::class.java)
            startActivity(intent)
        }

        // My Progress → Progress
        val progressOption: LinearLayout = findViewById(R.id.progressOption)
        progressOption.setOnClickListener {
            val intent = Intent(this, Graph::class.java)
            startActivity(intent)
        }

        // Notifications → Notification
        val notificationOption: LinearLayout = findViewById(R.id.notificationOption)
        notificationOption.setOnClickListener {
            val intent = Intent(this, Notifications::class.java)
            startActivity(intent)
        }

        // Sign out → Index
        val signOutOption: LinearLayout = findViewById(R.id.signOutOption)
        signOutOption.setOnClickListener {
            val intent = Intent(this, Index::class.java)
            startActivity(intent)
            finish()
        }
    }
}