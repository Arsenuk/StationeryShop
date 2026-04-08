package com.example.stationeryshop.ui

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.stationeryshop.R
import com.example.stationeryshop.utils.PrefManager

class LoginActivity : AppCompatActivity() {

    private lateinit var pref: PrefManager


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        pref = PrefManager(this)

        val etLogin = findViewById<EditText>(R.id.etLogin)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        val tvGoRegister = findViewById<TextView>(R.id.tvGoRegister)

        tvGoRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnLogin.setOnClickListener {

            val login = etLogin.text.toString()
            val password = etPassword.text.toString()

            if (login == pref.getLogin() && password == pref.getPassword()) {
                pref.setAuthorized(true)

                Toast.makeText(this, "Вхід успішний", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Невірні дані", Toast.LENGTH_SHORT).show()
            }
        }
    }
}