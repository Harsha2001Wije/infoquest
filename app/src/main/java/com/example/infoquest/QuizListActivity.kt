package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.infoquest.adapters.QuizAdapter
import com.example.infoquest.data.Quiz
import com.example.infoquest.data.QuizRepository

class QuizListActivity : AppCompatActivity() {
    
    private lateinit var cardDailyQuiz: CardView
    private lateinit var rvQuizzes: RecyclerView
    private lateinit var btnFilter: ImageButton
    
    private lateinit var quizAdapter: QuizAdapter
    private lateinit var quizRepository: QuizRepository
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("QuizListActivity", "onCreate started")
        
        try {
            setContentView(R.layout.activity_quiz_list_simple)
            Log.d("QuizListActivity", "Layout set successfully")
            
            initializeViews()
            Log.d("QuizListActivity", "Views initialized")
            
            setupRecyclerView()
            Log.d("QuizListActivity", "RecyclerView setup complete")
            
            setupClickListeners()
            Log.d("QuizListActivity", "Click listeners setup")
            
            loadQuizzes()
            Log.d("QuizListActivity", "Quizzes loaded")
            
        } catch (e: Exception) {
            Log.e("QuizListActivity", "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading quiz list: ${e.message}", Toast.LENGTH_LONG).show()
            finish()
        }
    }
    
    private fun initializeViews() {
        try {
            cardDailyQuiz = findViewById(R.id.card_daily_quiz)
            rvQuizzes = findViewById(R.id.rv_quizzes)
            btnFilter = findViewById(R.id.btn_filter)
            
            quizRepository = QuizRepository()
            Log.d("QuizListActivity", "All views found and repository created")
        } catch (e: Exception) {
            Log.e("QuizListActivity", "Error finding views: ${e.message}", e)
            throw e
        }
    }
    
    private fun setupRecyclerView() {
        quizAdapter = QuizAdapter(
            context = this,
            quizzes = emptyList(),
            onBookmarkClick = { quiz ->
                handleBookmarkClick(quiz)
            }
        )
        
        rvQuizzes.apply {
            layoutManager = LinearLayoutManager(this@QuizListActivity)
            adapter = quizAdapter
        }
    }
    
    private fun setupClickListeners() {
        cardDailyQuiz.setOnClickListener {
            val dailyQuiz = quizRepository.getDailyQuiz()
            startQuiz(dailyQuiz)
        }
        
        btnFilter.setOnClickListener {
            // TODO: Implement filter/sort functionality
            Toast.makeText(this, "Filter options coming soon!", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun loadQuizzes() {
        val allQuizzes = quizRepository.getAllQuizzes()
        // Exclude daily quiz from the list since it has its own featured section
        val regularQuizzes = allQuizzes.filter { it.id != "daily_quiz" }
        quizAdapter.updateQuizzes(regularQuizzes)
    }
    
    private fun startQuiz(quiz: Quiz) {
        val intent = Intent(this, QuizActivity::class.java).apply {
            putExtra("quiz", quiz)
        }
        startActivity(intent)
    }
    
    private fun handleBookmarkClick(quiz: Quiz) {
        // Here you would typically save the bookmark state to a database or preferences
        // For now, we'll just show a toast
        val message = if (quiz.isBookmarked) {
            "Quiz bookmarked successfully!"
        } else {
            "Quiz removed from bookmarks"
        }
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
