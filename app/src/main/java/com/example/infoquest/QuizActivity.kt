package com.example.infoquest

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import com.example.infoquest.data.Question
import com.example.infoquest.data.Quiz
import com.example.infoquest.data.QuizResult
import com.example.infoquest.data.UserAnswer

class QuizActivity : AppCompatActivity() {
    
    private lateinit var quiz: Quiz
    private var currentQuestionIndex = 0
    private var selectedAnswerIndex = -1
    private var startTime = 0L
    private var questionStartTime = 0L
    private var timer: CountDownTimer? = null
    private val userAnswers = mutableListOf<UserAnswer>()
    
    // Views
    private lateinit var btnBack: ImageButton
    private lateinit var tvQuizHeaderTitle: TextView
    private lateinit var tvTimer: TextView
    private lateinit var tvQuestionProgress: TextView
    private lateinit var tvProgressPercentage: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var layoutProgressIndicators: LinearLayout
    private lateinit var tvQuestion: TextView
    private lateinit var layoutAnswerOptions: LinearLayout
    private lateinit var btnPrevious: ImageButton
    private lateinit var btnSubmitAnswer: Button
    private lateinit var btnNext: ImageButton
    private lateinit var btnHint: TextView
    
    private val optionCards = mutableListOf<CardView>()
    private val optionTexts = mutableListOf<TextView>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)
        
        // Get quiz from intent
        quiz = intent.getParcelableExtra<Quiz>("quiz") ?: run {
            Toast.makeText(this, "Error loading quiz", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        
        initializeViews()
        setupClickListeners()
        setupProgressIndicators()
        loadQuestion()
        startTimer()
    }
    
    private fun initializeViews() {
        btnBack = findViewById(R.id.btn_back)
        tvQuizHeaderTitle = findViewById(R.id.tv_quiz_header_title)
        tvTimer = findViewById(R.id.tv_timer)
        tvQuestionProgress = findViewById(R.id.tv_question_progress)
        tvProgressPercentage = findViewById(R.id.tv_progress_percentage)
        progressBar = findViewById(R.id.progress_bar)
        layoutProgressIndicators = findViewById(R.id.layout_progress_indicators)
        tvQuestion = findViewById(R.id.tv_question)
        layoutAnswerOptions = findViewById(R.id.layout_answer_options)
        btnPrevious = findViewById(R.id.btn_previous)
        btnSubmitAnswer = findViewById(R.id.btn_submit_answer)
        btnNext = findViewById(R.id.btn_next)
        btnHint = findViewById(R.id.btn_hint)
        
        // Initialize option views
        optionCards.clear()
        optionTexts.clear()
        optionCards.add(findViewById(R.id.option_1))
        optionCards.add(findViewById(R.id.option_2))
        optionCards.add(findViewById(R.id.option_3))
        optionCards.add(findViewById(R.id.option_4))
        optionTexts.add(findViewById(R.id.tv_option_1))
        optionTexts.add(findViewById(R.id.tv_option_2))
        optionTexts.add(findViewById(R.id.tv_option_3))
        optionTexts.add(findViewById(R.id.tv_option_4))
        
        // Set header title
        tvQuizHeaderTitle.text = "Quiz: ${quiz.title.lowercase()}"
        
        startTime = System.currentTimeMillis()
    }
    
    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            showExitConfirmation()
        }
        
        btnPrevious.setOnClickListener {
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--
                loadQuestion()
            }
        }
        
        btnNext.setOnClickListener {
            if (currentQuestionIndex < quiz.questions.size - 1) {
                currentQuestionIndex++
                selectedAnswerIndex = -1
                loadQuestion()
            }
        }
        
        btnSubmitAnswer.setOnClickListener {
            submitAnswer()
        }
        
        btnHint.setOnClickListener {
            showHint()
        }
        
        // Option click listeners
        optionCards.forEachIndexed { index, card ->
            card.setOnClickListener {
                selectOption(index)
            }
        }
    }
    
    private fun setupProgressIndicators() {
        layoutProgressIndicators.removeAllViews()
        
        for (i in quiz.questions.indices) {
            val indicator = View(this).apply {
                layoutParams = LinearLayout.LayoutParams(16, 16).apply {
                    marginEnd = if (i < quiz.questions.size - 1) 8 else 0
                }
                background = ContextCompat.getDrawable(
                    this@QuizActivity,
                    if (i == currentQuestionIndex) R.drawable.bg_progress_indicator_active
                    else R.drawable.bg_progress_indicator_inactive
                )
            }
            layoutProgressIndicators.addView(indicator)
        }
    }
    
    private fun loadQuestion() {
        if (currentQuestionIndex >= quiz.questions.size) return
        
        val question = quiz.questions[currentQuestionIndex]
        questionStartTime = System.currentTimeMillis()
        
        // Update progress
        val progress = ((currentQuestionIndex + 1) * 100) / quiz.questions.size
        tvQuestionProgress.text = "Question  ${currentQuestionIndex + 1} of  ${quiz.questions.size}"
        tvProgressPercentage.text = "$progress%"
        progressBar.progress = progress
        
        // Update progress indicators
        setupProgressIndicators()
        
        // Load question
        tvQuestion.text = question.question
        
        // Load options
        question.options.forEachIndexed { index, option ->
            if (index < optionTexts.size) {
                optionTexts[index].text = option
                optionCards[index].visibility = View.VISIBLE
            }
        }
        
        // Hide unused options
        for (i in question.options.size until optionCards.size) {
            optionCards[i].visibility = View.GONE
        }
        
        // Reset selection
        resetOptionStyles()
        selectedAnswerIndex = -1
        updateSubmitButton()
        
        // Update navigation buttons
        btnPrevious.isEnabled = currentQuestionIndex > 0
        btnNext.visibility = if (currentQuestionIndex < quiz.questions.size - 1) View.VISIBLE else View.GONE
        
        // Show hint button if hint is available
        btnHint.visibility = if (question.hint != null) View.VISIBLE else View.GONE
    }
    
    private fun selectOption(index: Int) {
        selectedAnswerIndex = index
        
        // Reset all options
        resetOptionStyles()
        
        // Highlight selected option
        optionCards[index].setCardBackgroundColor(ContextCompat.getColor(this, R.color.selected_option))
        optionTexts[index].setTextColor(ContextCompat.getColor(this, R.color.selected_option_text))
        
        updateSubmitButton()
    }
    
    private fun resetOptionStyles() {
        optionCards.forEach { card ->
            card.setCardBackgroundColor(Color.WHITE)
        }
        optionTexts.forEach { text ->
            text.setTextColor(Color.BLACK)
        }
    }
    
    private fun updateSubmitButton() {
        btnSubmitAnswer.isEnabled = selectedAnswerIndex != -1
        btnSubmitAnswer.background = ContextCompat.getDrawable(
            this,
            if (selectedAnswerIndex != -1) R.drawable.bg_button_primary
            else R.drawable.bg_button_disabled
        )
    }
    
    private fun submitAnswer() {
        if (selectedAnswerIndex == -1) return
        
        val question = quiz.questions[currentQuestionIndex]
        val isCorrect = selectedAnswerIndex == question.correctAnswerIndex
        val timeTaken = System.currentTimeMillis() - questionStartTime
        
        // Store user answer
        val userAnswer = UserAnswer(
            questionId = question.id,
            selectedAnswerIndex = selectedAnswerIndex,
            isCorrect = isCorrect,
            timeTaken = timeTaken
        )
        
        // Update existing answer or add new one
        val existingIndex = userAnswers.indexOfFirst { it.questionId == question.id }
        if (existingIndex != -1) {
            userAnswers[existingIndex] = userAnswer
        } else {
            userAnswers.add(userAnswer)
        }
        
        // Show correct answer
        showAnswerFeedback(question, isCorrect)
    }
    
    private fun showAnswerFeedback(question: Question, isCorrect: Boolean) {
        // Highlight correct answer
        optionCards[question.correctAnswerIndex].setCardBackgroundColor(
            ContextCompat.getColor(this, R.color.correct_answer)
        )
        optionTexts[question.correctAnswerIndex].setTextColor(Color.WHITE)
        
        // Highlight wrong answer if selected
        if (!isCorrect) {
            optionCards[selectedAnswerIndex].setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.wrong_answer)
            )
            optionTexts[selectedAnswerIndex].setTextColor(Color.WHITE)
        }
        
        // Disable option clicking
        optionCards.forEach { it.isClickable = false }
        
        // Show explanation if available
        if (question.explanation != null) {
            AlertDialog.Builder(this)
                .setTitle(if (isCorrect) "Correct!" else "Incorrect")
                .setMessage(question.explanation)
                .setPositiveButton("Continue") { _, _ ->
                    proceedToNextQuestion()
                }
                .setCancelable(false)
                .show()
        } else {
            // Wait a moment then proceed
            btnSubmitAnswer.postDelayed({
                proceedToNextQuestion()
            }, 1500)
        }
        
        // Update submit button
        btnSubmitAnswer.text = "Next Question"
        btnSubmitAnswer.setOnClickListener {
            proceedToNextQuestion()
        }
    }
    
    private fun proceedToNextQuestion() {
        if (currentQuestionIndex < quiz.questions.size - 1) {
            currentQuestionIndex++
            selectedAnswerIndex = -1
            
            // Re-enable option clicking
            optionCards.forEach { it.isClickable = true }
            
            // Reset submit button
            btnSubmitAnswer.text = "Submit Answer"
            btnSubmitAnswer.setOnClickListener {
                submitAnswer()
            }
            
            loadQuestion()
        } else {
            finishQuiz()
        }
    }
    
    private fun showHint() {
        val question = quiz.questions[currentQuestionIndex]
        question.hint?.let { hint ->
            AlertDialog.Builder(this)
                .setTitle("Hint")
                .setMessage(hint)
                .setPositiveButton("Got it!") { _, _ -> }
                .show()
        }
    }
    
    private fun startTimer() {
        timer = object : CountDownTimer(Long.MAX_VALUE, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000
                val minutes = elapsedSeconds / 60
                val seconds = elapsedSeconds % 60
                tvTimer.text = String.format("%d:%02d", minutes, seconds)
            }
            
            override fun onFinish() {}
        }.start()
    }
    
    private fun finishQuiz() {
        timer?.cancel()
        
        val totalTime = System.currentTimeMillis() - startTime
        val correctAnswers = userAnswers.count { it.isCorrect }
        
        val quizResult = QuizResult(
            quizId = quiz.id,
            totalQuestions = quiz.questions.size,
            correctAnswers = correctAnswers,
            timeTaken = totalTime,
            answeredQuestions = userAnswers
        )
        
        val intent = Intent(this, QuizResultActivity::class.java).apply {
            putExtra("quiz_result", quizResult)
            putExtra("quiz", quiz)
        }
        startActivity(intent)
        finish()
    }
    
    private fun showExitConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Exit Quiz?")
            .setMessage("Are you sure you want to exit? Your progress will be lost.")
            .setPositiveButton("Exit") { _, _ ->
                timer?.cancel()
                finish()
            }
            .setNegativeButton("Continue") { _, _ -> }
            .show()
    }
    
    override fun onBackPressed() {
        showExitConfirmation()
    }
    
    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}
