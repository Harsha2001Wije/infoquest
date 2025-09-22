package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.infoquest.adapters.ScienceTopicAdapter
import com.example.infoquest.data.ScienceTopic

class ScienceActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ScienceTopicAdapter
    private lateinit var backButton: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_science)

        setupViews()
        setupRecyclerView()
        loadScienceTopics()
    }

    private fun setupViews() {
        backButton = findViewById(R.id.iv_back)
        backButton.setOnClickListener {
            finish()
        }

        // Setup search functionality if needed
        val searchButton = findViewById<ImageView>(R.id.iv_search)
        searchButton.setOnClickListener {
            // Navigate to search activity
            startActivity(Intent(this, SearchActivity::class.java))
        }

        // Setup notifications
        val notificationButton = findViewById<ImageView>(R.id.iv_notification)
        notificationButton.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.rv_science_topics)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ScienceTopicAdapter(emptyList()) { topic ->
            // Handle topic click - navigate to specific topic screens or show details
            when (topic.id) {
                "1" -> {
                    // Navigate to Black Holes content screen (you can create this later)
                    Toast.makeText(this, "Opening: ${topic.title}", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    // Handle other topics
                    Toast.makeText(this, "Opening: ${topic.title}", Toast.LENGTH_SHORT).show()
                    // You can add navigation to other topic screens here
                }
            }
        }
        recyclerView.adapter = adapter
    }

    private fun loadScienceTopics() {
        // Sample science topics based on the attached image showing science content
        val scienceTopics = listOf(
            ScienceTopic(
                id = "1",
                title = "The Fascinating World of Black Holes",
                duration = "8 min",
                rating = 4.8f,
                type = "Video",
                imageUrl = "https://example.com/blackhole.jpg"
            ),
            ScienceTopic(
                id = "2",
                title = "Solar System Basics",
                duration = "12 min",
                rating = 4.8f,
                type = "Article",
                imageUrl = "https://example.com/solar_system.jpg"
            ),
            ScienceTopic(
                id = "3",
                title = "Photosynthesis",
                duration = "10 min",
                rating = 4.8f,
                type = "Video",
                imageUrl = "https://example.com/photosynthesis.jpg"
            ),
            ScienceTopic(
                id = "4",
                title = "Human Body Systems",
                duration = "8 min",
                rating = 4.8f,
                type = "Article",
                imageUrl = "https://example.com/human_body.jpg"
            ),
            ScienceTopic(
                id = "5",
                title = "Physics Fundamentals",
                duration = "15 min",
                rating = 4.7f,
                type = "Video",
                imageUrl = "https://example.com/physics.jpg"
            ),
            ScienceTopic(
                id = "6",
                title = "Chemistry Experiments",
                duration = "20 min",
                rating = 4.9f,
                type = "Interactive",
                imageUrl = "https://example.com/chemistry.jpg"
            )
        )

        adapter.updateData(scienceTopics)
    }
}
