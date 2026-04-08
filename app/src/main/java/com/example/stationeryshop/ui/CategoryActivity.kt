package com.example.stationeryshop.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stationeryshop.R
import com.example.stationeryshop.data.Category

class CategoryActivity : AppCompatActivity() {

    private lateinit var adapter: CategoryAdapter
    private val list = mutableListOf<Category>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        val recycler = findViewById<RecyclerView>(R.id.recyclerViewCategories)

        // 🔹 наповнення списку
        list.add(Category("Ручки", "Інструмент для письма. Бувають гелеві, кулькові, пір'яні."))
        list.add(Category("Олівці", "Графітові або кольорові інструменти для малювання і письма."))
        list.add(Category("Зошити", "Паперові вироби для навчання та записів."))
        list.add(Category("Маркер", "Використовується для виділення тексту."))
        list.add(Category("Папір", "Основний матеріал для друку та письма."))

        adapter = CategoryAdapter(list)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
    }
}