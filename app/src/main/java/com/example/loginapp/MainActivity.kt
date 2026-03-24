package com.example.loginapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
class MainActivity : AppCompatActivity() {

    private val VALID_USERNAME = "admin"
    private val VALID_PASSWORD = "password123"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvError = findViewById<TextView>(R.id.tvError)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            tvError.visibility = View.GONE
            tvWelcome.visibility = View.GONE

            if (username.isEmpty()) {
                tvError.text = "⚠ Username tidak boleh kosong!"
                tvError.visibility = View.VISIBLE
                etUsername.requestFocus()
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                tvError.text = "⚠ Password tidak boleh kosong!"
                tvError.visibility = View.VISIBLE
                etPassword.requestFocus()
                return@setOnClickListener
            }

            if (password.length < 6) {
                tvError.text = "⚠ Password minimal 6 karakter!"
                tvError.visibility = View.VISIBLE
                etPassword.requestFocus()
                return@setOnClickListener
            }

            if (username == VALID_USERNAME && password == VALID_PASSWORD) {
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                // Pindah ke HomeActivity dan kirim username
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra("USERNAME", username)
                startActivity(intent)
                finish() // supaya tombol back tidak kembali ke login
            } else {
                tvError.text = "❌ Username atau password salah!"
                tvError.visibility = View.VISIBLE
                etPassword.text.clear()
            }
        }
    }
}