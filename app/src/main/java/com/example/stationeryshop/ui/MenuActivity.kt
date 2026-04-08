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
    private lateinit var tvWelcome: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        pref = PrefManager(this)

        tvWelcome = findViewById(R.id.tvWelcome)
        val btnList1 = findViewById<Button>(R.id.btnList1)
        val btnList2 = findViewById<Button>(R.id.btnList2)
        val btnProfile = findViewById<Button>(R.id.btnProfile)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnList1.setOnClickListener {
            startActivity(Intent(this, ProductListActivity::class.java))
        }

        btnList2.setOnClickListener {
            startActivity(Intent(this, CategoryActivity::class.java))
        }

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        btnLogout.setOnClickListener {
            pref.setAuthorized(false)

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    //  ОНОВЛЕННЯ ПІСЛЯ ПОВЕРНЕННЯ З PROFILE
    override fun onResume() {
        super.onResume()
        updateWelcomeText()
    }

    private fun updateWelcomeText() {
        val firstName = pref.getFirstName()
        val lastName = pref.getLastName()

        tvWelcome.text = "Привіт, $firstName $lastName!"
    }
}