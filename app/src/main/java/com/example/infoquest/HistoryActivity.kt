package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.infoquest.adapters.HistoryTopicAdapter
import com.example.infoquest.data.HistoryTopic

class HistoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: HistoryTopicAdapter
    private lateinit var backButton: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        setupViews()
        setupRecyclerView()
        loadHistoryTopics()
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
        recyclerView = findViewById(R.id.rv_history_topics)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = HistoryTopicAdapter(emptyList()) { topic ->
            // Handle topic click - navigate to specific topic screens
            when (topic.id) {
                "1" -> {
                    // Navigate to Buddhism Introduction screen
                    startActivity(Intent(this, BuddhismIntroductionActivity::class.java))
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

    private fun loadHistoryTopics() {
        // Use local drawable images for the first five topics
        val historyTopics = listOf(
            HistoryTopic(
                id = "1",
                title = getString(R.string.introduction_of_buddhism),
                duration = "8 min",
                rating = 4.8f,
                type = "Video",
                imageUrl = "buddism1"
            ),
            HistoryTopic(
                id = "2",
                title = getString(R.string.independence_sri_lanka),
                duration = "12 min",
                rating = 4.8f,
                type = "Audio",
                imageUrl = "buddism2"
            ),
            HistoryTopic(
                id = "3",
                title = getString(R.string.colonial_period),
                duration = "10 min",
                rating = 4.8f,
                type = "Article",
                imageUrl = "buddism3"
            ),
            HistoryTopic(
                id = "4",
                title = getString(R.string.ancient_irrigation),
                duration = "8 min",
                rating = 4.8f,
                type = "Video",
                imageUrl = "buddism4"
            ),
            HistoryTopic(
                id = "5",
                title = getString(R.string.kandyan_wars),
                duration = "10 min",
                rating = 4.8f,
                type = "Article",
                imageUrl = "buddism5"
            )
        )

        adapter.updateData(historyTopics)
    }
}
