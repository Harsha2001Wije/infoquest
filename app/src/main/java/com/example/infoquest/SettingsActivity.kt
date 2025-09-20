package com.example.infoquest

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class SettingsActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    
    // UI Components
    private lateinit var btnBack: ImageButton
    private lateinit var btnSearch: ImageButton
    private lateinit var btnNotifications: ImageButton
    
    // Notification Switches
    private lateinit var switchDailyReminders: Switch
    private lateinit var switchQuizReminders: Switch
    private lateinit var switchNewContent: Switch
    private lateinit var switchAchievements: Switch
    
    // Appearance Controls
    private lateinit var switchDarkMode: Switch
    private lateinit var btnTextSmall: Button
    private lateinit var btnTextMedium: Button
    private lateinit var btnTextLarge: Button
    
    // Privacy Switches
    private lateinit var switchShareActivity: Switch
    private lateinit var switchDataCollection: Switch
    
    // Menu Items
    private lateinit var menuFaqs: LinearLayout
    private lateinit var menuContactSupport: LinearLayout
    private lateinit var menuAbout: LinearLayout
    private lateinit var languageEnglish: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        
        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("InfoQuestSettings", Context.MODE_PRIVATE)
        
        initViews()
        setupClickListeners()
        loadSettings()
    }

    private fun initViews() {
        // Header buttons
        btnBack = findViewById(R.id.btn_back)
        btnSearch = findViewById(R.id.btn_search)
        btnNotifications = findViewById(R.id.btn_notifications)
        
        // Notification switches
        switchDailyReminders = findViewById(R.id.switch_daily_reminders)
        switchQuizReminders = findViewById(R.id.switch_quiz_reminders)
        switchNewContent = findViewById(R.id.switch_new_content)
        switchAchievements = findViewById(R.id.switch_achievements)
        
        // Appearance controls
        switchDarkMode = findViewById(R.id.switch_dark_mode)
        btnTextSmall = findViewById(R.id.btn_text_small)
        btnTextMedium = findViewById(R.id.btn_text_medium)
        btnTextLarge = findViewById(R.id.btn_text_large)
        
        // Privacy switches
        switchShareActivity = findViewById(R.id.switch_share_activity)
        switchDataCollection = findViewById(R.id.switch_data_collection)
        
        // Menu items
        menuFaqs = findViewById(R.id.menu_faqs)
        menuContactSupport = findViewById(R.id.menu_contact_support)
        menuAbout = findViewById(R.id.menu_about)
        languageEnglish = findViewById(R.id.language_english)
    }

    private fun setupClickListeners() {
        // Header buttons
        btnBack.setOnClickListener { 
            finish() 
        }
        
        btnSearch.setOnClickListener {
            // TODO: Implement search functionality
            showToast("Search functionality coming soon!")
        }
        
        btnNotifications.setOnClickListener {
            // TODO: Navigate to notifications
            showToast("Opening notifications...")
        }
        
        // Notification switches
        switchDailyReminders.setOnCheckedChangeListener { _, isChecked ->
            saveBooleanSetting("daily_reminders", isChecked)
            showToast(if (isChecked) "Daily reminders enabled" else "Daily reminders disabled")
        }
        
        switchQuizReminders.setOnCheckedChangeListener { _, isChecked ->
            saveBooleanSetting("quiz_reminders", isChecked)
            showToast(if (isChecked) "Quiz reminders enabled" else "Quiz reminders disabled")
        }
        
        switchNewContent.setOnCheckedChangeListener { _, isChecked ->
            saveBooleanSetting("new_content", isChecked)
            showToast(if (isChecked) "New content notifications enabled" else "New content notifications disabled")
        }
        
        switchAchievements.setOnCheckedChangeListener { _, isChecked ->
            saveBooleanSetting("achievements", isChecked)
            showToast(if (isChecked) "Achievement notifications enabled" else "Achievement notifications disabled")
        }
        
        // Dark mode switch
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            saveBooleanSetting("dark_mode", isChecked)
            applyTheme(isChecked)
            showToast(if (isChecked) "Dark mode enabled" else "Light mode enabled")
        }
        
        // Text size buttons
        btnTextSmall.setOnClickListener {
            setTextSize("small")
            updateTextSizeButtons("small")
            showToast("Small text size selected")
        }
        
        btnTextMedium.setOnClickListener {
            setTextSize("medium")
            updateTextSizeButtons("medium")
            showToast("Medium text size selected")
        }
        
        btnTextLarge.setOnClickListener {
            setTextSize("large")
            updateTextSizeButtons("large")
            showToast("Large text size selected")
        }
        
        // Privacy switches
        switchShareActivity.setOnCheckedChangeListener { _, isChecked ->
            saveBooleanSetting("share_activity", isChecked)
            showToast(if (isChecked) "Activity sharing enabled" else "Activity sharing disabled")
        }
        
        switchDataCollection.setOnCheckedChangeListener { _, isChecked ->
            saveBooleanSetting("data_collection", isChecked)
            showToast(if (isChecked) "Data collection enabled" else "Data collection disabled")
        }
        
        // Menu items
        menuFaqs.setOnClickListener {
            // TODO: Navigate to FAQs
            showToast("FAQs coming soon!")
        }
        
        menuContactSupport.setOnClickListener {
            // TODO: Navigate to contact support
            showToast("Contact support coming soon!")
        }
        
        menuAbout.setOnClickListener {
            // TODO: Navigate to about page
            showToast("About InfoQuest coming soon!")
        }
        
        languageEnglish.setOnClickListener {
            // TODO: Language selection
            showToast("Language selection coming soon!")
        }
    }

    private fun loadSettings() {
        // Load notification settings
        switchDailyReminders.isChecked = getBooleanSetting("daily_reminders", true)
        switchQuizReminders.isChecked = getBooleanSetting("quiz_reminders", true)
        switchNewContent.isChecked = getBooleanSetting("new_content", true)
        switchAchievements.isChecked = getBooleanSetting("achievements", true)
        
        // Load appearance settings
        switchDarkMode.isChecked = getBooleanSetting("dark_mode", false)
        val textSize = getStringSetting("text_size", "medium")
        updateTextSizeButtons(textSize)
        
        // Load privacy settings
        switchShareActivity.isChecked = getBooleanSetting("share_activity", false)
        switchDataCollection.isChecked = getBooleanSetting("data_collection", true)
    }

    private fun updateTextSizeButtons(selectedSize: String) {
        // Reset all buttons to default state
        btnTextSmall.setBackgroundResource(R.drawable.bg_text_size_button)
        btnTextMedium.setBackgroundResource(R.drawable.bg_text_size_button)
        btnTextLarge.setBackgroundResource(R.drawable.bg_text_size_button)
        
        btnTextSmall.setTextColor(getColor(R.color.quiz_secondary))
        btnTextMedium.setTextColor(getColor(R.color.quiz_secondary))
        btnTextLarge.setTextColor(getColor(R.color.quiz_secondary))
        
        // Highlight selected button
        when (selectedSize) {
            "small" -> {
                btnTextSmall.setBackgroundResource(R.drawable.bg_button_primary)
                btnTextSmall.setTextColor(getColor(R.color.white))
            }
            "medium" -> {
                btnTextMedium.setBackgroundResource(R.drawable.bg_button_primary)
                btnTextMedium.setTextColor(getColor(R.color.white))
            }
            "large" -> {
                btnTextLarge.setBackgroundResource(R.drawable.bg_button_primary)
                btnTextLarge.setTextColor(getColor(R.color.white))
            }
        }
    }

    private fun setTextSize(size: String) {
        saveStringSetting("text_size", size)
        // TODO: Apply text size changes throughout the app
    }

    private fun applyTheme(isDarkMode: Boolean) {
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }

    private fun saveBooleanSetting(key: String, value: Boolean) {
        sharedPreferences.edit().putBoolean(key, value).apply()
    }

    private fun getBooleanSetting(key: String, defaultValue: Boolean): Boolean {
        return sharedPreferences.getBoolean(key, defaultValue)
    }

    private fun saveStringSetting(key: String, value: String) {
        sharedPreferences.edit().putString(key, value).apply()
    }

    private fun getStringSetting(key: String, defaultValue: String): String {
        return sharedPreferences.getString(key, defaultValue) ?: defaultValue
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
