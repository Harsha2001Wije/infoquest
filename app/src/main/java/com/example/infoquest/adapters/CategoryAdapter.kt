package com.example.infoquest.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.graphics.drawable.DrawableCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.infoquest.R
import com.example.infoquest.data.Category
import kotlin.random.Random

class CategoryAdapter(
    private var categories: List<Category>,
    private val onClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.iv_category_image)
        val title: TextView = view.findViewById(R.id.tv_category_name)
        val description: TextView = view.findViewById(R.id.tv_category_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]

        // Set title and description from DB
        holder.title.text = category.name
        holder.description.text = category.description ?: ""

        // Load local drawable image for each category
        val imageRes = when (category.name.lowercase()) {
            "science" -> R.drawable.science_cat
            "history" -> R.drawable.history_cat
            "nature" -> R.drawable.nature_cat
            else -> R.drawable.placeholder_history
        }
        Glide.with(holder.itemView.context)
            .load(imageRes)
            .placeholder(R.drawable.placeholder_history)
            .centerCrop()
            .into(holder.image)

        // Handle item click
        holder.itemView.setOnClickListener { onClick(category) }
    }

    override fun getItemCount(): Int = categories.size

    fun updateData(newCategories: List<Category>) {
        categories = newCategories
        notifyDataSetChanged()
    }

    // Generate a random pastel color
    private fun getRandomColor(): Int {
        val r = Random.nextInt(100, 256)
        val g = Random.nextInt(100, 256)
        val b = Random.nextInt(100, 256)
        return Color.rgb(r, g, b)
    }
}
