package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.webkit.WebSettings
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class BuddhismIntroductionActivity : AppCompatActivity() {

    private lateinit var backButton: ImageView
    private lateinit var startLearningButton: AppCompatButton
    private lateinit var bookmarkButton: ImageView
    private lateinit var youtubeWebView: android.webkit.WebView

    private var isBookmarked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buddhism_introduction)

        setupViews()
        // Call the *class-level* function (not a local one)
        setupYoutubeWebView(videoId = "ruAoSivsxo4", autoplay = true)
    }

    private fun setupViews() {
        backButton = findViewById(R.id.iv_back)
        backButton.setOnClickListener { finish() }

        val searchButton = findViewById<ImageView>(R.id.iv_search)
        searchButton.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        val notificationButton = findViewById<ImageView>(R.id.iv_notification)
        notificationButton.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }

        startLearningButton = findViewById(R.id.btn_start_learning)
        startLearningButton.setOnClickListener {
            // Open QuizActivity with a real Buddhism quiz (3 questions)
            val intent = Intent(this, QuizActivity::class.java)
            val questions = listOf(
                com.example.infoquest.data.Question(
                    id = "q1",
                    question = "Who brought Buddhism to Sri Lanka?",
                    options = listOf("King Ashoka", "Arhant Mahinda", "King Devanampiya Tissa", "Arhant Sanghamitta"),
                    correctAnswerIndex = 1,
                    explanation = "Arhant Mahinda, son of Emperor Ashoka, brought Buddhism to Sri Lanka.",
                    hint = "He was the son of Emperor Ashoka."
                ),
                com.example.infoquest.data.Question(
                    id = "q2",
                    question = "What is the name of the first monastery established in Sri Lanka?",
                    options = listOf("Abhayagiri", "Jetavana", "Mahavihara", "Kelaniya"),
                    correctAnswerIndex = 2,
                    explanation = "Mahavihara was the first monastery established in Sri Lanka.",
                    hint = "It means 'Great Monastery'."
                ),
                com.example.infoquest.data.Question(
                    id = "q3",
                    question = "Which king converted to Buddhism after meeting Mahinda Thera?",
                    options = listOf("King Dutugemunu", "King Devanampiya Tissa", "King Parakramabahu", "King Vijayabahu"),
                    correctAnswerIndex = 1,
                    explanation = "King Devanampiya Tissa converted to Buddhism after meeting Mahinda Thera.",
                    hint = "He was the ruler of Anuradhapura."
                )
            )
            val quiz = com.example.infoquest.data.Quiz(
                id = "buddhism_intro_1",
                title = "Buddhism in Sri Lanka",
                description = "Test your knowledge about the introduction of Buddhism in Sri Lanka.",
                category = "History",
                difficulty = "Easy",
                estimatedTime = "8 min",
                questions = questions,
                isBookmarked = false
            )
            intent.putExtra("quiz", quiz)
            startActivity(intent)
        }

        bookmarkButton = findViewById(R.id.iv_bookmark)
        bookmarkButton.setOnClickListener { toggleBookmark() }

        youtubeWebView = findViewById(R.id.wv_youtube)
    }

    // ✅ Now this is a proper class-level private method (not nested)
    private fun setupYoutubeWebView(videoId: String, autoplay: Boolean = false) {
        val settings = youtubeWebView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.mediaPlaybackRequiresUserGesture = !autoplay
        settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
        settings.loadWithOverviewMode = true
        settings.useWideViewPort = true

        val auto = if (autoplay) "1" else "0"
        val html = """
            <html>
              <head>
                <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
                <style>html,body{margin:0;padding:0;height:100%;}</style>
              </head>
              <body>
                <iframe 
                  width="100%" height="100%"
                  src="https://www.youtube.com/embed/$videoId?rel=0&autoplay=$auto&playsinline=1&modestbranding=1"
                  title="YouTube video"
                  frameborder="0"
                  allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                  referrerpolicy="strict-origin-when-cross-origin"
                  allowfullscreen>
                </iframe>
              </body>
            </html>
        """.trimIndent()

        // Base URL helps YouTube load assets correctly
        youtubeWebView.loadDataWithBaseURL(
            "https://www.youtube.com",
            html,
            "text/html",
            "utf-8",
            null
        )
    }

    private fun toggleBookmark() {
        isBookmarked = !isBookmarked
        if (isBookmarked) {
            bookmarkButton.setImageResource(R.drawable.ic_bookmark_filled)
            Toast.makeText(this, "Added to bookmarks", Toast.LENGTH_SHORT).show()
        } else {
            bookmarkButton.setImageResource(R.drawable.ic_bookmark_outline)
            Toast.makeText(this, "Removed from bookmarks", Toast.LENGTH_SHORT).show()
        }
    }
}
