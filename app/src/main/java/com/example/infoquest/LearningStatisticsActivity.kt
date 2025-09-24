package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.infoquest.data.LearningStatisticsRepository

class LearningStatisticsActivity : AppCompatActivity() {

    // UI Elements
    private lateinit var btnBack: ImageButton
    private lateinit var btnSearch: ImageButton
    private lateinit var btnNotifications: ImageButton
    
    // Statistics TextViews
    private lateinit var tvTotalTime: TextView
    private lateinit var tvTopicsCompleted: TextView
    private lateinit var tvQuizzesCompleted: TextView
    private lateinit var tvAverageScore: TextView
    private lateinit var tvCurrentStreak: TextView
    private lateinit var tvLongestStreak: TextView
    
    // Repository
    private lateinit var statisticsRepository: LearningStatisticsRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_learning_statistics)

        statisticsRepository = LearningStatisticsRepository.getInstance(this)
        
        initializeViews()
        setupClickListeners()
        loadStatistics()
    }

    private fun initializeViews() {
        // Header buttons
        btnBack = findViewById(R.id.btn_back)
        btnSearch = findViewById(R.id.btn_search)
        btnNotifications = findViewById(R.id.btn_notifications)
        
        // Statistics TextViews
        tvTotalTime = findViewById(R.id.tv_total_time)
        tvTopicsCompleted = findViewById(R.id.tv_topics_completed)
        tvQuizzesCompleted = findViewById(R.id.tv_quizzes_completed)
        tvAverageScore = findViewById(R.id.tv_average_score)
        tvCurrentStreak = findViewById(R.id.tv_current_streak)
        tvLongestStreak = findViewById(R.id.tv_longest_streak)
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }

        btnSearch.setOnClickListener {
            // TODO: Implement search functionality
        }

        btnNotifications.setOnClickListener {
            val intent = Intent(this, NotificationsActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadStatistics() {
        // Initialize sample data if needed (for demo purposes)
        statisticsRepository.initializeSampleData()
        
        // Load actual statistics from repository with animations
        animateStatisticValue(tvTotalTime, statisticsRepository.getFormattedStudyTime())
        animateStatisticValue(tvTopicsCompleted, statisticsRepository.getTopicsCompleted().toString())
        animateStatisticValue(tvQuizzesCompleted, statisticsRepository.getQuizzesCompleted().toString())
        animateStatisticValue(tvAverageScore, "${statisticsRepository.getAverageScore()}%")
        animateStatisticValue(tvCurrentStreak, "${statisticsRepository.getCurrentStreak()} days")
        animateStatisticValue(tvLongestStreak, "${statisticsRepository.getLongestStreak()} days")
        
        // Note: Category performance and monthly progress are handled by the layout
        // In a real implementation, you might use custom views or chart libraries
        // like MPAndroidChart for more dynamic charts
    }
    
    private fun animateStatisticValue(textView: TextView, finalValue: String) {
        textView.alpha = 0f
        textView.text = finalValue
        textView.animate()
            .alpha(1f)
            .setDuration(500)
            .setStartDelay((0..300).random().toLong())
            .start()
    }

    // Method to get statistics from SharedPreferences or database
    private fun getStatisticsFromStorage(): LearningStatistics {
        // TODO: Implement actual data retrieval
        return LearningStatistics(
            totalTime = "42h 15m",
            topicsCompleted = 28,
            quizzesCompleted = 42,
            averageScore = 76,
            currentStreak = 5,
            longestStreak = 14,
            categoryPerformance = mapOf(
                "Science" to 92,
                "History" to 78,
                "Technology" to 84,
                "Nature" to 71,
                "Arts" to 65
            )
        )
    }

    // Method to update statistics
    fun updateStatistics(newStats: LearningStatistics) {
        tvTotalTime.text = newStats.totalTime
        tvTopicsCompleted.text = newStats.topicsCompleted.toString()
        tvQuizzesCompleted.text = newStats.quizzesCompleted.toString()
        tvAverageScore.text = "${newStats.averageScore}%"
        tvCurrentStreak.text = "${newStats.currentStreak} days"
        tvLongestStreak.text = "${newStats.longestStreak} days"
    }
}

// Data class to represent learning statistics
data class LearningStatistics(
    val totalTime: String,
    val topicsCompleted: Int,
    val quizzesCompleted: Int,
    val averageScore: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val categoryPerformance: Map<String, Int>
)
