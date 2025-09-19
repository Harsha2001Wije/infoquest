package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.infoquest.adapters.SearchResultsAdapter
import com.example.infoquest.data.SearchResult

class SearchActivity : AppCompatActivity() {
    
    private lateinit var btnBack: ImageButton
    private lateinit var etSearch: EditText
    private lateinit var btnFilter: ImageButton
    private lateinit var llCategories: LinearLayout
    private lateinit var llContentTypes: LinearLayout
    private lateinit var rvSearchResults: RecyclerView
    private lateinit var tvNoResults: TextView
    private lateinit var tvPopularSearches: TextView
    private lateinit var llPopularSearches: LinearLayout
    
    // Category filter buttons
    private lateinit var btnAllCategories: TextView
    private lateinit var btnScience: TextView
    private lateinit var btnHistory: TextView
    private lateinit var btnArts: TextView
    private lateinit var btnNature: TextView
    private lateinit var btnTechnology: TextView
    
    // Content type filter buttons
    private lateinit var btnAllTypes: TextView
    private lateinit var btnVideo: TextView
    private lateinit var btnAudio: TextView
    private lateinit var btnText: TextView
    
    // Popular search buttons
    private lateinit var popularSearch1: LinearLayout
    private lateinit var popularSearch2: LinearLayout
    
    private lateinit var searchAdapter: SearchResultsAdapter
    private var searchResults = mutableListOf<SearchResult>()
    private var selectedCategory = "All"
    private var selectedContentType = "All Types"
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)
        
        initializeViews()
        setupClickListeners()
        setupRecyclerView()
        setupSearchFunctionality()
        loadPopularSearches()
        
        // Focus on search input
        etSearch.requestFocus()
    }
    
    private fun initializeViews() {
        btnBack = findViewById(R.id.btn_back)
        etSearch = findViewById(R.id.et_search)
        btnFilter = findViewById(R.id.btn_filter)
        llCategories = findViewById(R.id.ll_categories)
        llContentTypes = findViewById(R.id.ll_content_types)
        rvSearchResults = findViewById(R.id.rv_search_results)
        tvNoResults = findViewById(R.id.tv_no_results)
        tvPopularSearches = findViewById(R.id.tv_popular_searches)
        llPopularSearches = findViewById(R.id.ll_popular_searches)
        
        // Category buttons
        btnAllCategories = findViewById(R.id.btn_all_categories)
        btnScience = findViewById(R.id.btn_science)
        btnHistory = findViewById(R.id.btn_history)
        btnArts = findViewById(R.id.btn_arts)
        btnNature = findViewById(R.id.btn_nature)
        btnTechnology = findViewById(R.id.btn_technology)
        
        // Content type buttons
        btnAllTypes = findViewById(R.id.btn_all_types)
        btnVideo = findViewById(R.id.btn_video)
        btnAudio = findViewById(R.id.btn_audio)
        btnText = findViewById(R.id.btn_text)
        
        // Popular search items
        popularSearch1 = findViewById(R.id.popular_search_1)
        popularSearch2 = findViewById(R.id.popular_search_2)
    }
    
    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }
        
        btnFilter.setOnClickListener {
            toggleFiltersVisibility()
        }
        
        // Category filter listeners
        btnAllCategories.setOnClickListener { selectCategory("All") }
        btnScience.setOnClickListener { selectCategory("Science") }
        btnHistory.setOnClickListener { selectCategory("History") }
        btnArts.setOnClickListener { selectCategory("Arts") }
        btnNature.setOnClickListener { selectCategory("Nature") }
        btnTechnology.setOnClickListener { selectCategory("Technology") }
        
        // Content type filter listeners
        btnAllTypes.setOnClickListener { selectContentType("All Types") }
        btnVideo.setOnClickListener { selectContentType("Video") }
        btnAudio.setOnClickListener { selectContentType("Audio") }
        btnText.setOnClickListener { selectContentType("Text") }
        
        // Popular search listeners
        popularSearch1.setOnClickListener {
            etSearch.setText("The Fascinating World of Black Holes")
            performSearch("The Fascinating World of Black Holes")
        }
        
        popularSearch2.setOnClickListener {
            etSearch.setText("Artificial Intelligence Basics")
            performSearch("Artificial Intelligence Basics")
        }
    }
    
    private fun setupRecyclerView() {
        searchAdapter = SearchResultsAdapter(searchResults) { searchResult ->
            // Handle search result click
            Toast.makeText(this, "Opening: ${searchResult.title}", Toast.LENGTH_SHORT).show()
            // Here you would navigate to the content detail page
        }
        
        rvSearchResults.layoutManager = LinearLayoutManager(this)
        rvSearchResults.adapter = searchAdapter
    }
    
    private fun setupSearchFunctionality() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s?.toString()?.trim() ?: ""
                if (query.isNotEmpty()) {
                    performSearch(query)
                    showSearchResults()
                } else {
                    showPopularSearches()
                }
            }
            
            override fun afterTextChanged(s: Editable?) {}
        })
    }
    
    private fun performSearch(query: String) {
        // Simulate search results based on query
        searchResults.clear()
        
        val allContent = getAllContent()
        val filteredContent = allContent.filter { content ->
            val matchesQuery = content.title.contains(query, ignoreCase = true) ||
                            content.description.contains(query, ignoreCase = true) ||
                            content.category.contains(query, ignoreCase = true)
            
            val matchesCategory = selectedCategory == "All" || content.category == selectedCategory
            val matchesContentType = selectedContentType == "All Types" || content.contentType == selectedContentType
            
            matchesQuery && matchesCategory && matchesContentType
        }
        
        searchResults.addAll(filteredContent)
        searchAdapter.notifyDataSetChanged()
        
        // Update UI based on results
        if (searchResults.isEmpty()) {
            showNoResults()
        } else {
            showSearchResults()
        }
    }
    
    private fun getAllContent(): List<SearchResult> {
        return listOf(
            SearchResult(
                id = "1",
                title = "The Fascinating World of Black Holes",
                description = "Explore the mysteries of these cosmic phenomena that challenge our understanding of physics.",
                category = "Science",
                contentType = "Video",
                duration = "4 min",
                imageUrl = "",
                isBookmarked = false
            ),
            SearchResult(
                id = "2",
                title = "Roman Architecture Marvels",
                description = "Discover the engineering genius behind ancient Roman architectural achievements.",
                category = "History",
                contentType = "Video",
                duration = "7 min",
                imageUrl = "",
                isBookmarked = false
            ),
            SearchResult(
                id = "3",
                title = "Artificial Intelligence Basics",
                description = "Learn the fundamentals of AI and how it's changing our world.",
                category = "Technology",
                contentType = "Video",
                duration = "5 min",
                imageUrl = "",
                isBookmarked = false
            ),
            SearchResult(
                id = "4",
                title = "Renaissance Art Techniques",
                description = "Understand the revolutionary techniques that defined Renaissance art.",
                category = "Arts",
                contentType = "Text",
                duration = "6 min",
                imageUrl = "",
                isBookmarked = false
            ),
            SearchResult(
                id = "5",
                title = "Climate Change and Ecosystems",
                description = "How climate change affects natural ecosystems around the world.",
                category = "Nature",
                contentType = "Audio",
                duration = "8 min",
                imageUrl = "",
                isBookmarked = false
            ),
            SearchResult(
                id = "6",
                title = "Quantum Computing Explained",
                description = "A beginner's guide to understanding quantum computing principles.",
                category = "Technology",
                contentType = "Video",
                duration = "12 min",
                imageUrl = "",
                isBookmarked = false
            ),
            SearchResult(
                id = "7",
                title = "Ancient Egyptian Mysteries",
                description = "Uncover the secrets of ancient Egyptian civilization and their remarkable achievements.",
                category = "History",
                contentType = "Audio",
                duration = "9 min",
                imageUrl = "",
                isBookmarked = false
            ),
            SearchResult(
                id = "8",
                title = "Marine Biology Wonders",
                description = "Explore the incredible diversity of life in our oceans.",
                category = "Science",
                contentType = "Text",
                duration = "5 min",
                imageUrl = "",
                isBookmarked = false
            )
        )
    }
    
    private fun selectCategory(category: String) {
        selectedCategory = category
        updateCategoryButtons()
        
        if (etSearch.text.toString().trim().isNotEmpty()) {
            performSearch(etSearch.text.toString().trim())
        }
    }
    
    private fun selectContentType(contentType: String) {
        selectedContentType = contentType
        updateContentTypeButtons()
        
        if (etSearch.text.toString().trim().isNotEmpty()) {
            performSearch(etSearch.text.toString().trim())
        }
    }
    
    private fun updateCategoryButtons() {
        val buttons = listOf(
            btnAllCategories to "All",
            btnScience to "Science",
            btnHistory to "History",
            btnArts to "Arts",
            btnNature to "Nature",
            btnTechnology to "Technology"
        )
        
        buttons.forEach { (button, category) ->
            if (category == selectedCategory) {
                button.setBackgroundResource(R.drawable.filter_button_selected)
                button.setTextColor(resources.getColor(android.R.color.white, theme))
            } else {
                button.setBackgroundResource(R.drawable.filter_button_unselected)
                button.setTextColor(resources.getColor(R.color.text_secondary, theme))
            }
        }
    }
    
    private fun updateContentTypeButtons() {
        val buttons = listOf(
            btnAllTypes to "All Types",
            btnVideo to "Video",
            btnAudio to "Audio",
            btnText to "Text"
        )
        
        buttons.forEach { (button, contentType) ->
            if (contentType == selectedContentType) {
                button.setBackgroundResource(R.drawable.filter_button_selected)
                button.setTextColor(resources.getColor(android.R.color.white, theme))
            } else {
                button.setBackgroundResource(R.drawable.filter_button_unselected)
                button.setTextColor(resources.getColor(R.color.text_secondary, theme))
            }
        }
    }
    
    private fun toggleFiltersVisibility() {
        val isVisible = llCategories.visibility == View.VISIBLE
        llCategories.visibility = if (isVisible) View.GONE else View.VISIBLE
        llContentTypes.visibility = if (isVisible) View.GONE else View.VISIBLE
    }
    
    private fun showSearchResults() {
        rvSearchResults.visibility = View.VISIBLE
        tvNoResults.visibility = View.GONE
        tvPopularSearches.visibility = View.GONE
        llPopularSearches.visibility = View.GONE
    }
    
    private fun showNoResults() {
        rvSearchResults.visibility = View.GONE
        tvNoResults.visibility = View.VISIBLE
        tvPopularSearches.visibility = View.GONE
        llPopularSearches.visibility = View.GONE
    }
    
    private fun showPopularSearches() {
        rvSearchResults.visibility = View.GONE
        tvNoResults.visibility = View.GONE
        tvPopularSearches.visibility = View.VISIBLE
        llPopularSearches.visibility = View.VISIBLE
    }
    
    private fun loadPopularSearches() {
        // Set up popular search items
        val search1Title = popularSearch1.findViewById<TextView>(R.id.tv_search_title)
        val search1Category = popularSearch1.findViewById<TextView>(R.id.tv_search_category)
        val search1Description = popularSearch1.findViewById<TextView>(R.id.tv_search_description)
        val search1Duration = popularSearch1.findViewById<TextView>(R.id.tv_search_duration)
        
        search1Title.text = "The Fascinating World of Black Holes"
        search1Category.text = "Science"
        search1Description.text = "Explore the mysteries of these cosmic phenomena that challenge our understanding of physics."
        search1Duration.text = "4 min"
        
        val search2Title = popularSearch2.findViewById<TextView>(R.id.tv_search_title_2)
        val search2Category = popularSearch2.findViewById<TextView>(R.id.tv_search_category_2)
        val search2Description = popularSearch2.findViewById<TextView>(R.id.tv_search_description_2)
        val search2Duration = popularSearch2.findViewById<TextView>(R.id.tv_search_duration_2)
        
        search2Title.text = "Artificial Intelligence Basics"
        search2Category.text = "Technology"
        search2Description.text = "Learn the fundamentals of AI and how it's changing our world."
        search2Duration.text = "5 min"
    }
}
