package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.infoquest.utils.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProfileActivity : AppCompatActivity() {

    private lateinit var btnSearch: ImageButton
    private lateinit var btnNotifications: ImageButton
    private lateinit var editProfileIcon: android.widget.ImageView
    private lateinit var menuDetailedStats: LinearLayout
    private lateinit var menuSettings: LinearLayout
    private lateinit var menuLogout: LinearLayout

    // Bottom navigation
    private lateinit var tabHome: LinearLayout
    private lateinit var tabCategories: LinearLayout
    private lateinit var tabQuizzes: LinearLayout
    private lateinit var tabProfile: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        initializeViews()
        setupClickListeners()
        highlightProfileTab()
    }

    private fun initializeViews() {
        // Header buttons
        btnSearch = findViewById(R.id.btn_search)
        btnNotifications = findViewById(R.id.btn_notifications)
        editProfileIcon = findViewById(R.id.edit_profile_icon)

        // Menu options
        menuDetailedStats = findViewById(R.id.menu_detailed_stats)
        menuSettings = findViewById(R.id.menu_settings)
        menuLogout = findViewById(R.id.menu_logout)

        // Bottom navigation
        tabHome = findViewById(R.id.tab_home)
        tabCategories = findViewById(R.id.tab_categories)
        tabQuizzes = findViewById(R.id.tab_quizzes)
        tabProfile = findViewById(R.id.tab_profile)
    }

    private fun setupClickListeners() {
        // Header buttons
        btnSearch.setOnClickListener {
            Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show()
        }

        btnNotifications.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }

        // Edit profile icon
        editProfileIcon.setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        // Menu options
        menuDetailedStats.setOnClickListener {
            startActivity(Intent(this, LearningStatisticsActivity::class.java))
        }

        menuSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        menuLogout.setOnClickListener {
            showLogoutDialog()
        }

        // Bottom navigation
        tabHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        tabCategories.setOnClickListener {
            startActivity(Intent(this, CategoriesActivity::class.java))
            finish()
        }

        tabQuizzes.setOnClickListener {
            startActivity(Intent(this, QuizListActivity::class.java))
            finish()
        }

        tabProfile.setOnClickListener {
            // Already on profile screen
        }
    }

    private fun highlightProfileTab() {
        // Update the profile tab to show as selected
        tabProfile.isSelected = true

        // You can also change the background or icon to show selected state
        // This depends on your bottom navigation implementation
    }

    private fun showLogoutDialog() {
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle("Log Out")
        builder.setMessage("Are you sure you want to log out?")

        builder.setPositiveButton("Log Out") { _, _ ->
            performLogout()
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        builder.show()
    }

    private fun performLogout() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                SupabaseClient.client.auth.signOut()
                withContext(Dispatchers.Main) {
                    val intent = Intent(this@ProfileActivity, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                    Toast.makeText(this@ProfileActivity, "Logged out successfully", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@ProfileActivity, "Error logging out: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}