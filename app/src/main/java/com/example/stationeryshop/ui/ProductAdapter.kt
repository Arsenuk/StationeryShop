package com.example.stationeryshop.ui

import android.text.InputType
import android.view.*
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.example.stationeryshop.R
import com.example.stationeryshop.data.Product

class ProductAdapter(
    private val list: MutableList<Product>
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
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
        holder.tvPrice.text = "${product.price} грн"

        // ✅ Видалення
        holder.btnDelete.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                list.removeAt(pos)
                notifyItemRemoved(pos)
            }
        }

        // ✅ Редагування
        holder.itemView.setOnClickListener {

            val context = holder.itemView.context

            val layout = LinearLayout(context)
            layout.orientation = LinearLayout.VERTICAL

            val inputName = EditText(context)
            val inputPrice = EditText(context)

            inputName.hint = "Назва"
            inputPrice.hint = "Ціна"

            inputPrice.inputType =
                InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL

            inputName.setText(product.name)
            inputPrice.setText(product.price.toString())

            layout.addView(inputName)
            layout.addView(inputPrice)

            AlertDialog.Builder(context)
                .setTitle("Редагувати товар")
                .setView(layout)
                .setPositiveButton("Зберегти") { _, _ ->

                    val pos = holder.adapterPosition
                    if (pos == RecyclerView.NO_POSITION) return@setPositiveButton

                    val name = inputName.text.toString()
                    val price = inputPrice.text.toString().toDoubleOrNull()

                    if (name.isNotBlank()) {
                        product.name = name
                        product.price = price ?: 0.0
                        notifyItemChanged(pos)
                    }
                }
                .setNegativeButton("Скасувати", null)
                .show()
        }
    }
}