package com.example.infoquest.data

import android.content.Context
import android.content.SharedPreferences

class LearningStatisticsRepository private constructor(context: Context) {

    private val preferences: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "learning_statistics"
        private const val KEY_TOTAL_STUDY_TIME = "total_study_time"
        private const val KEY_TOPICS_COMPLETED = "topics_completed"
        private const val KEY_QUIZZES_COMPLETED = "quizzes_completed"
        private const val KEY_TOTAL_QUIZ_SCORE = "total_quiz_score"
        private const val KEY_CURRENT_STREAK = "current_streak"
        private const val KEY_LONGEST_STREAK = "longest_streak"
        private const val KEY_LAST_ACTIVITY_DATE = "last_activity_date"

        // Category performance keys
        private const val KEY_SCIENCE_SCORE = "science_score"
        private const val KEY_SCIENCE_TOTAL = "science_total"
        private const val KEY_HISTORY_SCORE = "history_score"
        private const val KEY_HISTORY_TOTAL = "history_total"
        private const val KEY_TECHNOLOGY_SCORE = "technology_score"
        private const val KEY_TECHNOLOGY_TOTAL = "technology_total"
        private const val KEY_NATURE_SCORE = "nature_score"
        private const val KEY_NATURE_TOTAL = "nature_total"
        private const val KEY_ARTS_SCORE = "arts_score"
        private const val KEY_ARTS_TOTAL = "arts_total"

        @Volatile
        private var INSTANCE: LearningStatisticsRepository? = null

        fun getInstance(context: Context): LearningStatisticsRepository {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: LearningStatisticsRepository(context.applicationContext).also { INSTANCE = it }
            }
        }
    }

    // Get total study time in minutes
    fun getTotalStudyTime(): Int {
        return preferences.getInt(KEY_TOTAL_STUDY_TIME, 0)
    }

    // Add study time in minutes
    fun addStudyTime(minutes: Int) {
        val currentTime = getTotalStudyTime()
        preferences.edit().putInt(KEY_TOTAL_STUDY_TIME, currentTime + minutes).apply()
        updateStreak()
    }

    // Get formatted time string (e.g., "42h 15m")
    fun getFormattedStudyTime(): String {
        val totalMinutes = getTotalStudyTime()
        val hours = totalMinutes / 60
        val minutes = totalMinutes % 60
        return "${hours}h ${minutes}m"
    }

    // Topics
    fun getTopicsCompleted(): Int {
        return preferences.getInt(KEY_TOPICS_COMPLETED, 0)
    }

    fun incrementTopicsCompleted() {
        val current = getTopicsCompleted()
        preferences.edit().putInt(KEY_TOPICS_COMPLETED, current + 1).apply()
        updateStreak()
    }

    // Quizzes
    fun getQuizzesCompleted(): Int {
        return preferences.getInt(KEY_QUIZZES_COMPLETED, 0)
    }

    fun addQuizResult(score: Int, totalQuestions: Int) {
        val currentQuizzes = getQuizzesCompleted()
        val currentTotalScore = preferences.getInt(KEY_TOTAL_QUIZ_SCORE, 0)
        
        preferences.edit()
            .putInt(KEY_QUIZZES_COMPLETED, currentQuizzes + 1)
            .putInt(KEY_TOTAL_QUIZ_SCORE, currentTotalScore + score)
            .apply()
        
        updateStreak()
    }

    // Average score percentage
    fun getAverageScore(): Int {
        val quizzesCompleted = getQuizzesCompleted()
        if (quizzesCompleted == 0) return 0
        
        val totalScore = preferences.getInt(KEY_TOTAL_QUIZ_SCORE, 0)
        // Assuming each quiz has 10 questions for percentage calculation
        val maxPossibleScore = quizzesCompleted * 10
        return if (maxPossibleScore > 0) (totalScore * 100 / maxPossibleScore) else 0
    }

    // Streaks
    fun getCurrentStreak(): Int {
        return preferences.getInt(KEY_CURRENT_STREAK, 0)
    }

    fun getLongestStreak(): Int {
        return preferences.getInt(KEY_LONGEST_STREAK, 0)
    }

    private fun updateStreak() {
        val today = System.currentTimeMillis() / (1000 * 60 * 60 * 24) // Days since epoch
        val lastActivityDay = preferences.getLong(KEY_LAST_ACTIVITY_DATE, 0)
        
        val currentStreak = getCurrentStreak()
        val longestStreak = getLongestStreak()
        
        when {
            lastActivityDay == 0L -> {
                // First activity
                preferences.edit()
                    .putInt(KEY_CURRENT_STREAK, 1)
                    .putInt(KEY_LONGEST_STREAK, Math.max(1, longestStreak))
                    .putLong(KEY_LAST_ACTIVITY_DATE, today)
                    .apply()
            }
            lastActivityDay == today -> {
                // Same day, no change needed
            }
            lastActivityDay == today - 1 -> {
                // Consecutive days
                val newCurrentStreak = currentStreak + 1
                preferences.edit()
                    .putInt(KEY_CURRENT_STREAK, newCurrentStreak)
                    .putInt(KEY_LONGEST_STREAK, Math.max(newCurrentStreak, longestStreak))
                    .putLong(KEY_LAST_ACTIVITY_DATE, today)
                    .apply()
            }
            else -> {
                // Streak broken
                preferences.edit()
                    .putInt(KEY_CURRENT_STREAK, 1)
                    .putLong(KEY_LAST_ACTIVITY_DATE, today)
                    .apply()
            }
        }
    }

    // Category performance
    fun addCategoryScore(category: String, score: Int, totalQuestions: Int) {
        val scoreKey = "${category.lowercase()}_score"
        val totalKey = "${category.lowercase()}_total"
        
        val currentScore = preferences.getInt(scoreKey, 0)
        val currentTotal = preferences.getInt(totalKey, 0)
        
        preferences.edit()
            .putInt(scoreKey, currentScore + score)
            .putInt(totalKey, currentTotal + totalQuestions)
            .apply()
    }

    fun getCategoryPerformance(): Map<String, Int> {
        return mapOf(
            "Science" to getCategoryPercentage(KEY_SCIENCE_SCORE, KEY_SCIENCE_TOTAL),
            "History" to getCategoryPercentage(KEY_HISTORY_SCORE, KEY_HISTORY_TOTAL),
            "Technology" to getCategoryPercentage(KEY_TECHNOLOGY_SCORE, KEY_TECHNOLOGY_TOTAL),
            "Nature" to getCategoryPercentage(KEY_NATURE_SCORE, KEY_NATURE_TOTAL),
            "Arts" to getCategoryPercentage(KEY_ARTS_SCORE, KEY_ARTS_TOTAL)
        )
    }

    private fun getCategoryPercentage(scoreKey: String, totalKey: String): Int {
        val score = preferences.getInt(scoreKey, 0)
        val total = preferences.getInt(totalKey, 0)
        return if (total > 0) (score * 100 / total) else 0
    }

    // Initialize with sample data for demo purposes
    fun initializeSampleData() {
        if (preferences.getBoolean("sample_data_initialized", false)) {
            return // Already initialized
        }

        preferences.edit()
            .putInt(KEY_TOTAL_STUDY_TIME, 2535) // 42h 15m
            .putInt(KEY_TOPICS_COMPLETED, 28)
            .putInt(KEY_QUIZZES_COMPLETED, 42)
            .putInt(KEY_TOTAL_QUIZ_SCORE, 319) // ~76% average
            .putInt(KEY_CURRENT_STREAK, 5)
            .putInt(KEY_LONGEST_STREAK, 14)
            
            // Category sample data
            .putInt(KEY_SCIENCE_SCORE, 92)
            .putInt(KEY_SCIENCE_TOTAL, 100)
            .putInt(KEY_HISTORY_SCORE, 78)
            .putInt(KEY_HISTORY_TOTAL, 100)
            .putInt(KEY_TECHNOLOGY_SCORE, 84)
            .putInt(KEY_TECHNOLOGY_TOTAL, 100)
            .putInt(KEY_NATURE_SCORE, 71)
            .putInt(KEY_NATURE_TOTAL, 100)
            .putInt(KEY_ARTS_SCORE, 65)
            .putInt(KEY_ARTS_TOTAL, 100)
            
            .putBoolean("sample_data_initialized", true)
            .apply()
    }
}
