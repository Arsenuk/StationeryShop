package com.example.stationeryshop.ui

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AlertDialog
import com.example.stationeryshop.R
import com.example.stationeryshop.data.Product
import org.json.JSONArray

class ProductListActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private val list = mutableListOf<Product>()

    private lateinit var prefs: SharedPreferences
    private val PREF_KEY = "products_list"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        // 🔹 завантаження даних
        loadProducts()

        adapter = ProductAdapter(list)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        // 🔹 додавання товару
        btnAdd.setOnClickListener {
            val input = EditText(this)

            AlertDialog.Builder(this)
                .setTitle("Новий товар")
                .setView(input)
                .setPositiveButton("Додати") { _, _ ->
                    val text = input.text.toString()

                    if (text.isNotBlank()) {
                        list.add(Product(text))
                        adapter.notifyDataSetChanged()
                        saveProducts()
                    }
                }
                .setNegativeButton("Скасувати", null)
                .show()
        }
    }

    // 🔹 завантаження списку
    private fun loadProducts() {
        val json = prefs.getString(PREF_KEY, null)

        if (json != null) {
            val array = JSONArray(json)
            for (i in 0 until array.length()) {
                list.add(Product(array.getString(i)))
            }
        } else {
            // 🔹 початкові товари
            list.add(Product("Ручка"))
            list.add(Product("Олівець"))
            list.add(Product("Зошит"))
            list.add(Product("Маркер"))
            list.add(Product("Ластик"))
            list.add(Product("Лінійка"))
            list.add(Product("Клей"))
            list.add(Product("Ножиці"))
            list.add(Product("Папір A4"))
            list.add(Product("Папка"))
        }
    }

    // 🔹 збереження списку
    private fun saveProducts() {
        val array = JSONArray()

        for (product in list) {
            array.put(product.name)
        }

        prefs.edit()
            .putString(PREF_KEY, array.toString())
            .apply()
    }

    // 🔹 автоматичне збереження при виході
    override fun onPause() {
        super.onPause()
        saveProducts()
    }
}