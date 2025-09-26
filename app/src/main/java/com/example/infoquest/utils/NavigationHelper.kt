package com.example.infoquest.utils

import android.content.Context
import android.content.Intent
import com.example.infoquest.*

/**
 * Navigation utility class to handle navigation between activities
 */
object NavigationHelper {
    
    fun navigateToHome(context: Context) {
        val intent = Intent(context, MainActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToCategories(context: Context) {
        val intent = Intent(context, CategoriesActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToQuizzes(context: Context) {
        val intent = Intent(context, QuizListActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToProfile(context: Context) {
        val intent = Intent(context, ProfileActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToNotifications(context: Context) {
        val intent = Intent(context, NotificationsActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToSettings(context: Context) {
        val intent = Intent(context, SettingsActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToLearningStatistics(context: Context) {
        val intent = Intent(context, LearningStatisticsActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToEditProfile(context: Context) {
        val intent = Intent(context, EditProfileActivity::class.java)
        context.startActivity(intent)
    }
    
    fun navigateToLogin(context: Context, clearStack: Boolean = false) {
        val intent = Intent(context, LoginActivity::class.java)
        if (clearStack) {
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        context.startActivity(intent)
    }
}
