package com.example.infoquest

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.io.IOException

class EditProfileActivity : AppCompatActivity() {

    private lateinit var btnBack: ImageButton
    private lateinit var btnSearchEdit: ImageButton
    private lateinit var btnNotificationsEdit: ImageButton
    private lateinit var btnChangePhoto: android.widget.ImageView
    private lateinit var editProfileImage: android.widget.ImageView
    private lateinit var editName: EditText
    private lateinit var editBio: EditText
    private lateinit var editEmail: EditText
    private lateinit var editPhone: EditText
    private lateinit var btnSaveProfile: Button
    
    // Interest tags
    private lateinit var tagScience: TextView
    private lateinit var tagHistory: TextView
    private lateinit var tagTechnology: TextView
    private lateinit var tagArts: TextView
    private lateinit var tagNature: TextView
    
    // Notification switches
    private lateinit var switchQuizReminders: Switch
    private lateinit var switchAchievements: Switch
    private lateinit var switchDailyTips: Switch
    
    // Selected interests set
    private val selectedInterests = mutableSetOf<String>()
    
    companion object {
        private const val REQUEST_IMAGE_PICK = 1001
        private const val REQUEST_IMAGE_CAPTURE = 1002
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)
        
        initializeViews()
        setupClickListeners()
        loadCurrentUserData()
        setupInterestTags()
    }

    private fun initializeViews() {
        // Header buttons
        btnBack = findViewById(R.id.btn_back)
        btnSearchEdit = findViewById(R.id.btn_search_edit)
        btnNotificationsEdit = findViewById(R.id.btn_notifications_edit)
        
        // Profile image
        btnChangePhoto = findViewById(R.id.btn_change_photo)
        editProfileImage = findViewById(R.id.edit_profile_image)
        
        // Form fields
        editName = findViewById(R.id.edit_name)
        editBio = findViewById(R.id.edit_bio)
        editEmail = findViewById(R.id.edit_email)
        editPhone = findViewById(R.id.edit_phone)
        
        // Interest tags
        tagScience = findViewById(R.id.tag_science)
        tagHistory = findViewById(R.id.tag_history)
        tagTechnology = findViewById(R.id.tag_technology)
        tagArts = findViewById(R.id.tag_arts)
        tagNature = findViewById(R.id.tag_nature)
        
        // Notification switches
        switchQuizReminders = findViewById(R.id.switch_quiz_reminders)
        switchAchievements = findViewById(R.id.switch_achievements)
        switchDailyTips = findViewById(R.id.switch_daily_tips)
        
        // Save button
        btnSaveProfile = findViewById(R.id.btn_save_profile)
    }

    private fun setupClickListeners() {
        // Header buttons
        btnBack.setOnClickListener {
            onBackPressed()
        }
        
        btnSearchEdit.setOnClickListener {
            Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show()
        }
        
        btnNotificationsEdit.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }
        
        // Profile image change
        btnChangePhoto.setOnClickListener {
            showImagePickerDialog()
        }
        
        // Save button
        btnSaveProfile.setOnClickListener {
            saveProfile()
        }
    }
    
    private fun setupInterestTags() {
        // Initialize selected interests (default: Science and History)
        selectedInterests.addAll(listOf("Science", "History"))
        updateTagAppearance()
        
        // Set click listeners for interest tags
        tagScience.setOnClickListener { toggleInterest("Science", tagScience) }
        tagHistory.setOnClickListener { toggleInterest("History", tagHistory) }
        tagTechnology.setOnClickListener { toggleInterest("Technology", tagTechnology) }
        tagArts.setOnClickListener { toggleInterest("Arts", tagArts) }
        tagNature.setOnClickListener { toggleInterest("Nature", tagNature) }
    }
    
    private fun toggleInterest(interest: String, tagView: TextView) {
        if (selectedInterests.contains(interest)) {
            selectedInterests.remove(interest)
        } else {
            selectedInterests.add(interest)
        }
        updateTagAppearance()
    }
    
    private fun updateTagAppearance() {
        updateTagStyle(tagScience, "Science")
        updateTagStyle(tagHistory, "History")
        updateTagStyle(tagTechnology, "Technology")
        updateTagStyle(tagArts, "Arts")
        updateTagStyle(tagNature, "Nature")
    }
    
    private fun updateTagStyle(tagView: TextView, interest: String) {
        if (selectedInterests.contains(interest)) {
            tagView.alpha = 1.0f
            tagView.isSelected = true
        } else {
            tagView.alpha = 0.5f
            tagView.isSelected = false
        }
    }
    
    private fun loadCurrentUserData() {
        // Load current user data from SharedPreferences or database
        val sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE)
        
        editName.setText(sharedPreferences.getString("user_name", "Harsha"))
        editBio.setText(sharedPreferences.getString("user_bio", "Passionate learner | Science enthusiast | Always curious"))
        editEmail.setText(sharedPreferences.getString("user_email", "harsha@example.com"))
        editPhone.setText(sharedPreferences.getString("user_phone", "+1 234 567 8900"))
        
        // Load notification preferences
        switchQuizReminders.isChecked = sharedPreferences.getBoolean("quiz_reminders", true)
        switchAchievements.isChecked = sharedPreferences.getBoolean("achievement_notifications", true)
        switchDailyTips.isChecked = sharedPreferences.getBoolean("daily_tips", false)
        
        // Load interests
        val interests = sharedPreferences.getStringSet("user_interests", setOf("Science", "History"))
        interests?.let {
            selectedInterests.clear()
            selectedInterests.addAll(it)
            updateTagAppearance()
        }
    }
    
    private fun showImagePickerDialog() {
        val options = arrayOf("Choose from Gallery", "Take Photo", "Cancel")
        
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle("Select Profile Picture")
        builder.setItems(options) { dialog, which ->
            when (which) {
                0 -> openGallery()
                1 -> openCamera()
                2 -> dialog.dismiss()
            }
        }
        builder.show()
    }
    
    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, REQUEST_IMAGE_PICK)
    }
    
    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(packageManager) != null) {
            startActivityForResult(intent, REQUEST_IMAGE_CAPTURE)
        } else {
            Toast.makeText(this, "Camera not available", Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        
        if (resultCode == Activity.RESULT_OK) {
            when (requestCode) {
                REQUEST_IMAGE_PICK -> {
                    data?.data?.let { uri ->
                        setProfileImage(uri)
                    }
                }
                REQUEST_IMAGE_CAPTURE -> {
                    data?.extras?.let { extras ->
                        val imageBitmap = extras.get("data") as Bitmap
                        editProfileImage.setImageBitmap(imageBitmap)
                        // TODO: Save bitmap to storage if needed
                    }
                }
            }
        }
    }
    
    private fun setProfileImage(uri: Uri) {
        try {
            val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri)
            editProfileImage.setImageBitmap(bitmap)
            // TODO: Save image URI or bitmap for later use
        } catch (e: IOException) {
            Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun saveProfile() {
        // Validate input
        val name = editName.text.toString().trim()
        val bio = editBio.text.toString().trim()
        val email = editEmail.text.toString().trim()
        val phone = editPhone.text.toString().trim()
        
        if (name.isEmpty()) {
            editName.error = "Name is required"
            editName.requestFocus()
            return
        }
        
        if (email.isEmpty()) {
            editEmail.error = "Email is required"
            editEmail.requestFocus()
            return
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.error = "Please enter a valid email"
            editEmail.requestFocus()
            return
        }
        
        // Save to SharedPreferences
        val sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        
        editor.putString("user_name", name)
        editor.putString("user_bio", bio)
        editor.putString("user_email", email)
        editor.putString("user_phone", phone)
        editor.putStringSet("user_interests", selectedInterests)
        
        // Save notification preferences
        editor.putBoolean("quiz_reminders", switchQuizReminders.isChecked)
        editor.putBoolean("achievement_notifications", switchAchievements.isChecked)
        editor.putBoolean("daily_tips", switchDailyTips.isChecked)
        
        editor.apply()
        
        // Show success message
        Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show()
        
        // Navigate back to profile
        finish()
    }
    
    override fun onBackPressed() {
        // Show confirmation dialog if there are unsaved changes
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle("Discard Changes?")
        builder.setMessage("You have unsaved changes. Are you sure you want to go back?")
        
        builder.setPositiveButton("Discard") { _, _ ->
            super.onBackPressed()
        }
        
        builder.setNegativeButton("Stay") { dialog, _ ->
            dialog.dismiss()
        }
        
        builder.show()
    }
}
