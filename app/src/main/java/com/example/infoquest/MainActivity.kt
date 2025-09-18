package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private var btnSearch: ImageButton? = null
    private var btnNotifications: ImageButton? = null
    private lateinit var btnBookmark: ImageButton
    private lateinit var btnNextFact: ImageButton
    private lateinit var tvViewAllCategories: TextView
    private lateinit var tvViewAllRecommended: TextView

    // Categories (nullable so we can safely skip if not present)
    private var categoryScience: LinearLayout? = null
    private var categoryHistory: LinearLayout? = null
    private var categoryArts: LinearLayout? = null
    private var categoryNature: LinearLayout? = null
    private var categoryTechnology: LinearLayout? = null

    // Bottom navigation
    private lateinit var tabHome: LinearLayout
    private lateinit var tabCategories: LinearLayout
    private lateinit var tabQuizzes: LinearLayout
    private lateinit var tabProfile: LinearLayout

    // Content items
    private lateinit var contentBlackHoles: CardView
    private lateinit var contentRomanArchitecture: CardView
    private lateinit var contentQuantumComputing: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupHeaderNotificationButton()
        setupClickListeners()
        setupRecommendedContent()
    }

    private fun setupHeaderNotificationButton() {
        // Try direct ID first; else look inside header (don’t assume header type)
        btnNotifications = findViewById(R.id.btn_notifications)
            ?: findViewById<android.view.View?>(R.id.header)?.findViewById(R.id.btn_notifications)

        btnNotifications?.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }
    }

    private fun initializeViews() {
        // Header buttons (don’t assume header type)
        btnSearch = findViewById(R.id.btn_search)
            ?: findViewById<android.view.View?>(R.id.header)?.findViewById(R.id.btn_search)

        // Did You Know section
        btnBookmark = findViewById(R.id.btn_bookmark)
        btnNextFact = findViewById(R.id.btn_next_fact)

        // View All buttons
        tvViewAllCategories = findViewById(R.id.tv_view_all_categories)
        tvViewAllRecommended = findViewById(R.id.tv_view_all_recommended)

        // Categories (nullable — some layouts might not include all)
        categoryScience = findViewById(R.id.category_science)
        categoryHistory = findViewById(R.id.category_history)
//        categoryArts = findViewById(R.id.category_arts) // OK if missing → stays null
        categoryNature = findViewById(R.id.category_nature)
        categoryTechnology = findViewById(R.id.category_technology)

        // Bottom navigation
        tabHome = findViewById(R.id.tab_home)
        tabCategories = findViewById(R.id.tab_categories)
        tabQuizzes = findViewById(R.id.tab_quizzes)
        tabProfile = findViewById(R.id.tab_profile)

        // Content items
        contentBlackHoles = findViewById(R.id.content_black_holes)
        contentRomanArchitecture = findViewById(R.id.content_roman_architecture)
        contentQuantumComputing = findViewById(R.id.content_quantum_computing)
    }

    private fun setupClickListeners() {
        // Header buttons
        btnSearch?.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        // Did You Know section
        btnBookmark.setOnClickListener {
            Toast.makeText(this, "Fact bookmarked", Toast.LENGTH_SHORT).show()
        }
        btnNextFact.setOnClickListener {
            Toast.makeText(this, "Next fact", Toast.LENGTH_SHORT).show()
        }

        // View All buttons
        tvViewAllCategories.setOnClickListener {
            startActivity(Intent(this, CategoriesActivity::class.java))
        }
        tvViewAllRecommended.setOnClickListener {
            Toast.makeText(this, "View All Recommended", Toast.LENGTH_SHORT).show()
        }

        // Categories (only if present)
        categoryScience?.setOnClickListener {
            Toast.makeText(this, "Science category selected", Toast.LENGTH_SHORT).show()
        }
        categoryHistory?.setOnClickListener {
            Toast.makeText(this, "History category selected", Toast.LENGTH_SHORT).show()
        }
        categoryArts?.setOnClickListener {   // won’t crash if null
            Toast.makeText(this, "Arts category selected", Toast.LENGTH_SHORT).show()
        }
        categoryNature?.setOnClickListener {
            Toast.makeText(this, "Nature category selected", Toast.LENGTH_SHORT).show()
        }
        categoryTechnology?.setOnClickListener {
            Toast.makeText(this, "Technology category selected", Toast.LENGTH_SHORT).show()
        }

        // Bottom navigation
        tabHome.setOnClickListener { /* already on home */ }
        tabCategories.setOnClickListener {
            startActivity(Intent(this, CategoriesActivity::class.java))
        }
        tabQuizzes.setOnClickListener {
            startActivity(Intent(this, QuizListActivity::class.java))
        }
        tabProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Content items
        contentBlackHoles.setOnClickListener {
            Toast.makeText(this, "Black Holes content clicked", Toast.LENGTH_SHORT).show()
        }
        contentRomanArchitecture.setOnClickListener {
            Toast.makeText(this, "Roman Architecture content clicked", Toast.LENGTH_SHORT).show()
        }
        contentQuantumComputing.setOnClickListener {
            Toast.makeText(this, "Quantum Computing content clicked", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupRecommendedContent() {
        // Use your own drawables from res/drawable/
        setupContentItem(
            contentBlackHoles,
            R.drawable.black_hole, // black_hole.jpg
            "Science",
            getString(R.string.black_holes_title),
            getString(R.string.black_holes_description),
            getString(R.string.duration_4_min)
        )
        setupContentItem(
            contentRomanArchitecture,
            R.drawable.buddism4, // roman_architecture.jpg
            "History",
            getString(R.string.roman_architecture_title),
            getString(R.string.roman_architecture_description),
            getString(R.string.duration_7_min)
        )
        setupContentItem(
            contentQuantumComputing,
            R.drawable.tec_cat, // quantum_computing.jpg
            "Technology",
            getString(R.string.quantum_computing_title),
            getString(R.string.quantum_computing_description),
            getString(R.string.duration_5_min)
        )
    }

    private fun setupContentItem(
        cardView: CardView,
        imageRes: Int,
        category: String,
        title: String,
        description: String,
        duration: String
    ) {
        val imageView = cardView.findViewById<ImageView>(R.id.iv_content_image)
        val categoryTextView = cardView.findViewById<TextView>(R.id.tv_content_category)
        val titleTextView = cardView.findViewById<TextView>(R.id.tv_content_title)
        val descriptionTextView = cardView.findViewById<TextView>(R.id.tv_content_description)
        val durationTextView = cardView.findViewById<TextView>(R.id.tv_duration)
        val playButton = cardView.findViewById<ImageButton>(R.id.btn_play)
        val bookmarkButton = cardView.findViewById<ImageButton>(R.id.btn_content_bookmark)

        // Ensure good crop for different aspect ratios
        imageView.scaleType = ImageView.ScaleType.CENTER_CROP
        imageView.setImageResource(imageRes)

        categoryTextView.text = category
        titleTextView.text = title
        descriptionTextView.text = description
        durationTextView.text = duration

        playButton.setOnClickListener {
            Toast.makeText(this, "Playing: $title", Toast.LENGTH_SHORT).show()
        }
        bookmarkButton.setOnClickListener {
            Toast.makeText(this, "Bookmarked: $title", Toast.LENGTH_SHORT).show()
        }
    }
}
