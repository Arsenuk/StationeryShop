package com.example.stationeryshop.ui

import androidx.appcompat.app.AlertDialog
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.stationeryshop.R
import com.example.stationeryshop.data.Product

class ProductAdapter(
    private val list: MutableList<Product>
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val btnDelete: Button = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val product = list[position]
        holder.tvName.text = product.name

        // 🔴 Видалення
        holder.btnDelete.setOnClickListener {
            list.removeAt(position)
            notifyDataSetChanged()
        }

        // 🔴 Редагування
        holder.itemView.setOnClickListener {
            val input = EditText(holder.itemView.context)
            input.setText(product.name)

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Редагувати")
                .setView(input)
                .setPositiveButton("OK") { _, _ ->
                    product.name = input.text.toString()
                    notifyDataSetChanged()
                }
                .setNegativeButton("Скасувати", null)
                .show()
        }
    }
}