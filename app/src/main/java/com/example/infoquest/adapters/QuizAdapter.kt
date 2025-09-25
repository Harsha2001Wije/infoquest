package com.example.infoquest.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.infoquest.QuizActivity
import com.example.infoquest.R
import com.example.infoquest.data.Quiz

class QuizAdapter(
    private val context: Context,
    private var quizzes: List<Quiz>,
    private val onBookmarkClick: ((Quiz) -> Unit)? = null
) : RecyclerView.Adapter<QuizAdapter.QuizViewHolder>() {

    inner class QuizViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivQuizImage: ImageView = itemView.findViewById(R.id.iv_quiz_image)
        val tvQuizTitle: TextView = itemView.findViewById(R.id.tv_quiz_title)
        val tvQuizDescription: TextView = itemView.findViewById(R.id.tv_quiz_description)
        val tvQuizCategory: TextView = itemView.findViewById(R.id.tv_quiz_category)
        val tvQuizDifficulty: TextView = itemView.findViewById(R.id.tv_quiz_difficulty)
        val tvQuizDuration: TextView = itemView.findViewById(R.id.tv_quiz_duration)
        val tvQuestionCount: TextView = itemView.findViewById(R.id.tv_question_count)
        val btnBookmark: ImageButton = itemView.findViewById(R.id.btn_bookmark_quiz)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuizViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quiz, parent, false)
        return QuizViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuizViewHolder, position: Int) {
        val quiz = quizzes[position]
        
        holder.tvQuizTitle.text = quiz.title
        holder.tvQuizDescription.text = quiz.description
        holder.tvQuizCategory.text = quiz.category
        holder.tvQuizDifficulty.text = quiz.difficulty
        holder.tvQuizDuration.text = quiz.estimatedTime
        holder.tvQuestionCount.text = "${quiz.totalQuestions} questions"
        
        // Set category background color
        holder.tvQuizCategory.setBackgroundResource(getCategoryBackgroundColor(quiz.category))
        
        // Set quiz image based on category
        holder.ivQuizImage.setImageResource(getCategoryImage(quiz.category))
        
        // Handle bookmark state
        holder.btnBookmark.setImageResource(
            if (quiz.isBookmarked) R.drawable.ic_bookmark_filled 
            else R.drawable.ic_bookmark_border
        )
        
        // Click listeners
        holder.itemView.setOnClickListener {
            val intent = Intent(context, QuizActivity::class.java).apply {
                putExtra("quiz", quiz)
            }
            context.startActivity(intent)
        }
        
        holder.btnBookmark.setOnClickListener {
            quiz.isBookmarked = !quiz.isBookmarked
            holder.btnBookmark.setImageResource(
                if (quiz.isBookmarked) R.drawable.ic_bookmark_filled 
                else R.drawable.ic_bookmark_border
            )
            
            onBookmarkClick?.invoke(quiz)
            
            val message = if (quiz.isBookmarked) "Quiz bookmarked" else "Quiz removed from bookmarks"
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int = quizzes.size

    fun updateQuizzes(newQuizzes: List<Quiz>) {
        quizzes = newQuizzes
        notifyDataSetChanged()
    }
    
    private fun getCategoryBackgroundColor(category: String): Int {
        return when (category.lowercase()) {
            "science" -> R.drawable.bg_category_science
            "history" -> R.drawable.bg_category_history
            "technology" -> R.drawable.bg_category_technology
            "nature" -> R.drawable.bg_category_nature
            "arts" -> R.drawable.bg_category_arts
            else -> R.drawable.bg_category_default
        }
    }
    
    private fun getCategoryImage(category: String): Int {
        return when (category.lowercase()) {
            "science" -> R.drawable.ic_science
            "history" -> R.drawable.icon_history
            "technology" -> R.drawable.ic_technology
            "nature" -> R.drawable.ic_nature
            "arts" -> R.drawable.ic_arts
            else -> R.drawable.ic_quiz_default
        }
    }
}
