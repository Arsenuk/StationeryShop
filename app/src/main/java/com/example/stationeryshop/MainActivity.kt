package com.example.stationeryshop

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.stationeryshop.ui.LoginActivity
import com.example.stationeryshop.ui.MenuActivity
import com.example.stationeryshop.ui.RegisterActivity
import com.example.stationeryshop.utils.PrefManager

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pref = PrefManager(this)

//        pref.setAuthorized(false)

        if (pref.isAuthorized()) {
            startActivity(Intent(this, MenuActivity::class.java))
        } else {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        finish()
    }
}