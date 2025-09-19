package com.example.infoquest

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.infoquest.adapters.CategoryAdapter
import com.example.infoquest.data.Category
import com.example.infoquest.utils.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.*

class CategoriesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CategoryAdapter
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_categories)

        // Setup RecyclerView
        recyclerView = findViewById(R.id.rv_categories)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Setup Adapter
        adapter = CategoryAdapter(emptyList()) { category ->
            when (category.name.lowercase()) {
                "history" -> {
                    // Navigate to History Activity
                    val intent = Intent(this, HistoryActivity::class.java)
                    startActivity(intent)
                }
                "science" -> {
                    // Navigate to Science Activity
                    val intent = Intent(this, ScienceActivity::class.java)
                    startActivity(intent)
                }
                else -> {
                    Toast.makeText(this, "Clicked: ${category.name}", Toast.LENGTH_SHORT).show()
                }
            }
        }
        recyclerView.adapter = adapter

        // Fetch categories from Supabase
        fetchCategories()
    }

    private fun fetchCategories() {
        scope.launch {
            try {
                val categories: List<Category> = SupabaseClient.client.postgrest["categories"]
                    .select()
                    .decodeList<Category>()

                // Update RecyclerView on Main Thread
                withContext(Dispatchers.Main) {
                    adapter.updateData(categories)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@CategoriesActivity,
                        "Error fetching categories: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        scope.cancel() // Cancel coroutines to avoid leaks
    }
}
