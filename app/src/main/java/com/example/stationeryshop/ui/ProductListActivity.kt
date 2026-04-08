package com.example.stationeryshop.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stationeryshop.R
import com.example.stationeryshop.data.Product

class ProductListActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private val list = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        // 🔹 стартові 10 елементів
        for (i in 1..10) {
            list.add(Product("Товар $i"))
        }

        adapter = ProductAdapter(list)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        // 🔹 додавання
        btnAdd.setOnClickListener {
            val input = EditText(this)

            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Новий товар")
                .setView(input)
                .setPositiveButton("Додати") { _, _ ->
                    list.add(Product(input.text.toString()))
                    adapter.notifyDataSetChanged()
                }
                .setNegativeButton("Скасувати", null)
                .show()
        }
    }
}