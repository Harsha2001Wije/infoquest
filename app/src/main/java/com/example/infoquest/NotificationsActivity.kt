package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class NotificationsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Back button
        findViewById<ImageView>(R.id.iv_back).setOnClickListener {
            finish()
        }

        // Search button
        findViewById<ImageView>(R.id.iv_search).setOnClickListener {
            // TODO: Implement search functionality
        }

        // Notification items
        findViewById<LinearLayout>(R.id.notification_daily_fact).setOnClickListener {
            // TODO: Handle daily fact notification click
            handleNotificationClick("daily_fact")
        }

        findViewById<LinearLayout>(R.id.notification_quiz_reminder).setOnClickListener {
            // TODO: Handle quiz reminder notification click
            handleNotificationClick("quiz_reminder")
        }

        findViewById<LinearLayout>(R.id.notification_achievement).setOnClickListener {
            // TODO: Handle achievement notification click
            handleNotificationClick("achievement")
        }

        findViewById<LinearLayout>(R.id.notification_new_content).setOnClickListener {
            // TODO: Handle new content notification click
            handleNotificationClick("new_content")
        }

        // Bottom navigation
        findViewById<LinearLayout>(R.id.nav_home).setOnClickListener {
            navigateToHome()
        }

        findViewById<LinearLayout>(R.id.nav_categories).setOnClickListener {
            navigateToCategories()
        }

        findViewById<LinearLayout>(R.id.nav_quizzes).setOnClickListener {
            navigateToQuizzes()
        }

        findViewById<LinearLayout>(R.id.nav_profile).setOnClickListener {
            navigateToProfile()
        }
    }

    private fun handleNotificationClick(notificationType: String) {
        when (notificationType) {
            "daily_fact" -> {
                // Navigate to daily fact screen or show fact details
                // TODO: Implement navigation to daily fact
            }
            "quiz_reminder" -> {
                // Navigate to the specific quiz (Black Holes quiz)
                // TODO: Implement navigation to quiz
            }
            "achievement" -> {
                // Show achievement details or navigate to achievements page
                // TODO: Implement achievement details
            }
            "new_content" -> {
                // Navigate to the new content (Roman Empire content)
                // TODO: Implement navigation to new content
            }
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToCategories() {
        val intent = Intent(this, CategoriesActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToQuizzes() {
        // TODO: Create QuizzesActivity and navigate to it
        // val intent = Intent(this, QuizzesActivity::class.java)
        // startActivity(intent)
    }

    private fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        startActivity(intent)
    }
}
