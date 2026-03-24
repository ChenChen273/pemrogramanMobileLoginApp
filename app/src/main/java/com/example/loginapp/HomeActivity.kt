package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Ambil username yang dikirim dari MainActivity
        val username = intent.getStringExtra("USERNAME") ?: "User"
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        tvGreeting.text = "Halo, $username! 👋"

        // Tombol logout
        val btnLogout = findViewById<CardView>(R.id.cardLogout)
        btnLogout.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Aksi tiap menu card (opsional, bisa dikembangkan)
        findViewById<CardView>(R.id.cardProfile).setOnClickListener {
            android.widget.Toast.makeText(this, "Menu Profil", android.widget.Toast.LENGTH_SHORT).show()
        }
        findViewById<CardView>(R.id.cardSettings).setOnClickListener {
            android.widget.Toast.makeText(this, "Menu Pengaturan", android.widget.Toast.LENGTH_SHORT).show()
        }
        findViewById<CardView>(R.id.cardHistory).setOnClickListener {
            android.widget.Toast.makeText(this, "Menu Riwayat", android.widget.Toast.LENGTH_SHORT).show()
        }
        findViewById<CardView>(R.id.cardHelp).setOnClickListener {
            android.widget.Toast.makeText(this, "Menu Bantuan", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}