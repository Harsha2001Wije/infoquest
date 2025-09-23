package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.infoquest.data.Quiz
import com.example.infoquest.data.QuizResult

class QuizResultActivity : AppCompatActivity() {
    
    private lateinit var quizResult: QuizResult
    private lateinit var quiz: Quiz
    
    // Views
    private lateinit var btnClose: ImageButton
    private lateinit var btnShare: ImageButton
    private lateinit var progressScore: ProgressBar
    private lateinit var tvScorePercentage: TextView
    private lateinit var tvResultMessage: TextView
    private lateinit var tvScoreDetails: TextView
    private lateinit var tvTimeTaken: TextView
    private lateinit var btnReviewAnswers: Button
    private lateinit var btnTryAgain: Button
    private lateinit var btnBackToQuizzes: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz_result)
        
        // Get data from intent
        quizResult = intent.getParcelableExtra<QuizResult>("quiz_result") ?: run {
            Toast.makeText(this, "Error loading quiz result", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        
        quiz = intent.getParcelableExtra<Quiz>("quiz") ?: run {
            Toast.makeText(this, "Error loading quiz data", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        
        initializeViews()
        setupClickListeners()
        displayResults()
    }
    
    private fun initializeViews() {
        btnClose = findViewById(R.id.btn_close)
        btnShare = findViewById(R.id.btn_share)
        progressScore = findViewById(R.id.progress_score)
        tvScorePercentage = findViewById(R.id.tv_score_percentage)
        tvResultMessage = findViewById(R.id.tv_result_message)
        tvScoreDetails = findViewById(R.id.tv_score_details)
        tvTimeTaken = findViewById(R.id.tv_time_taken)
        btnReviewAnswers = findViewById(R.id.btn_review_answers)
        btnTryAgain = findViewById(R.id.btn_try_again)
        btnBackToQuizzes = findViewById(R.id.btn_back_to_quizzes)
    }
    
    private fun setupClickListeners() {
        btnClose.setOnClickListener {
            finish()
        }
        
        btnShare.setOnClickListener {
            shareResult()
        }
        
        btnReviewAnswers.setOnClickListener {
            // TODO: Implement review answers functionality
            Toast.makeText(this, "Review answers feature coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        btnTryAgain.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java).apply {
                putExtra("quiz", quiz)
            }
            startActivity(intent)
            finish()
        }
        
        btnBackToQuizzes.setOnClickListener {
            val intent = Intent(this, QuizListActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
    
    private fun displayResults() {
        val scorePercentage = (quizResult.correctAnswers * 100) / quizResult.totalQuestions
        
        // Update score display
        tvScorePercentage.text = "$scorePercentage%"
        progressScore.progress = scorePercentage
        
        // Update result message based on score
        tvResultMessage.text = when (scorePercentage) {
            in 90..100 -> "Excellent!"
            in 80..89 -> "Great job!"
            in 70..79 -> "Good work!"
            in 60..69 -> "Not bad!"
            else -> "Keep trying!"
        }
        
        // Update score details
        tvScoreDetails.text = "You got ${quizResult.correctAnswers} out of ${quizResult.totalQuestions} questions correct"
        
        // Update time taken
        val minutes = (quizResult.timeTaken / 1000) / 60
        val seconds = (quizResult.timeTaken / 1000) % 60
        tvTimeTaken.text = String.format("Completed in %d:%02d", minutes, seconds)
    }
    
    private fun shareResult() {
        val scorePercentage = (quizResult.correctAnswers * 100) / quizResult.totalQuestions
        val shareText = "I just completed the '${quiz.title}' quiz on InfoQuest and scored $scorePercentage%! " +
                "Got ${quizResult.correctAnswers} out of ${quizResult.totalQuestions} questions correct. " +
                "Challenge yourself and try it too! #InfoQuest #Quiz"
        
        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }
        
        startActivity(Intent.createChooser(shareIntent, "Share your quiz result"))
    }
    
    override fun onBackPressed() {
        // Go back to quiz list instead of the quiz activity
        val intent = Intent(this, QuizListActivity::class.java)
        startActivity(intent)
        finish()
    }
}
