package com.example.stationeryshop.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.stationeryshop.R
import com.example.stationeryshop.utils.PrefManager

class MenuActivity : AppCompatActivity() {

    private lateinit var pref: PrefManager

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        pref = PrefManager(this)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnList1 = findViewById<Button>(R.id.btnList1)
        val btnList2 = findViewById<Button>(R.id.btnList2)
        val btnProfile = findViewById<Button>(R.id.btnProfile)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // 🔷 Вітання
        val firstName = getSharedPreferences("user_prefs", MODE_PRIVATE)
            .getString("firstName", "")
        val lastName = getSharedPreferences("user_prefs", MODE_PRIVATE)
            .getString("lastName", "")

        tvWelcome.text = "Привіт, $firstName $lastName!"

        // 🔷 Кнопки (поки просто Toast)
        btnList1.setOnClickListener {
            startActivity(Intent(this, ProductListActivity::class.java))
        }

        btnList2.setOnClickListener {
            Toast.makeText(this, "Список 2", Toast.LENGTH_SHORT).show()
        }

        btnProfile.setOnClickListener {
            Toast.makeText(this, "Профіль", Toast.LENGTH_SHORT).show()
        }

        // 🔴 Logout
        btnLogout.setOnClickListener {
            pref.setAuthorized(false)

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}