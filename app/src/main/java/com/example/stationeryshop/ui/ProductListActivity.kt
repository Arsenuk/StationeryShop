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
import org.json.JSONObject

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

        loadProducts()

        adapter = ProductAdapter(list)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        btnAdd.setOnClickListener {

            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.VERTICAL

            val inputName = EditText(this)
            val inputPrice = EditText(this)

            inputName.hint = "Назва"
            inputPrice.hint = "Ціна"

            inputPrice.inputType =
                android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL

            layout.addView(inputName)
            layout.addView(inputPrice)

            AlertDialog.Builder(this)
                .setTitle("Новий товар")
                .setView(layout)
                .setPositiveButton("Додати") { _, _ ->

                    val name = inputName.text.toString()
                    val price = inputPrice.text.toString().toDoubleOrNull()

                    if (name.isBlank()) {
                        Toast.makeText(this, "Введіть назву", Toast.LENGTH_SHORT).show()
                        return@setPositiveButton
                    }

                    val finalPrice = price ?: 0.0

                    list.add(Product(name, finalPrice))
                    adapter.notifyItemInserted(list.size - 1)
                    saveProducts()
                }
                .setNegativeButton("Скасувати", null)
                .show()
        }
    }

    private fun loadProducts() {
        val json = prefs.getString(PREF_KEY, null)

        if (json != null) {
            try {
                val array = JSONArray(json)
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    list.add(
                        Product(
                            obj.getString("name"),
                            obj.getDouble("price")
                        )
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()

                // якщо дані пошкоджені — очищаємо
                prefs.edit().remove(PREF_KEY).apply()

                // додаємо дефолтні
                list.add(Product("Ручка", 10.0))
                list.add(Product("Олівець", 5.0))
                list.add(Product("Зошит", 25.0))
                list.add(Product("Маркер", 23.0))
                list.add(Product("Ластик", 12.0))
                list.add(Product("Лінійка", 25.0))
                list.add(Product("Клей", 55.0))
                list.add(Product("Ножиці", 20.0))
                list.add(Product("Папір A4", 35.0))
                list.add(Product("Папка", 12.0))
            }
        } else {
            list.add(Product("Ручка", 10.0))
            list.add(Product("Олівець", 5.0))
            list.add(Product("Зошит", 25.0))
            list.add(Product("Маркер", 23.0))
            list.add(Product("Ластик", 12.0))
            list.add(Product("Лінійка", 25.0))
            list.add(Product("Клей", 55.0))
            list.add(Product("Ножиці", 20.0))
            list.add(Product("Папір A4", 35.0))
            list.add(Product("Папка", 12.0))
        }
    }

    private fun saveProducts() {
        val array = JSONArray()

        for (product in list) {
            val obj = JSONObject()
            obj.put("name", product.name)
            obj.put("price", product.price)
            array.put(obj)
        }

        prefs.edit()
            .putString(PREF_KEY, array.toString())
            .apply()
    }

    override fun onPause() {
        super.onPause()
        saveProducts()
    }
}