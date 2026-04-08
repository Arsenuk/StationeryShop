package com.example.stationeryshop.ui

import android.app.AlertDialog
import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.stationeryshop.R
import com.example.stationeryshop.data.Category

class CategoryAdapter(
    private val list: List<Category>
) : RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvCategoryName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val category = list[position]

        holder.name.text = category.name

        // 🔥 клік → AlertDialog
        holder.itemView.setOnClickListener {
            AlertDialog.Builder(holder.itemView.context)
                .setTitle(category.name)
                .setMessage(category.description)
                .setPositiveButton("OK", null)
                .show()
        }
    }
}