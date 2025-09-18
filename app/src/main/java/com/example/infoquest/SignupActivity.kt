package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.widget.*
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.infoquest.utils.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class SignupActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var ivPasswordToggle: ImageView
    private lateinit var ivConfirmPasswordToggle: ImageView
    private lateinit var cbTermsAgreement: CheckBox
    private lateinit var tvTermsOfService: TextView
    private lateinit var tvPrivacyPolicy: TextView
    private lateinit var btnSignUp: Button
    private lateinit var tvSignIn: TextView
    private lateinit var btnGoogleSignUp: ImageButton
    private lateinit var btnFacebookSignUp: ImageButton

    private var isPasswordVisible = false
    private var isConfirmPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        initializeViews()
        setupClickListeners()
        setupBackPressedCallback()
    }

    private fun initializeViews() {
        etFullName = findViewById(R.id.et_full_name)
        etEmail = findViewById(R.id.et_email)
        etPassword = findViewById(R.id.et_password)
        etConfirmPassword = findViewById(R.id.et_confirm_password)
        ivPasswordToggle = findViewById(R.id.iv_password_toggle)
        ivConfirmPasswordToggle = findViewById(R.id.iv_confirm_password_toggle)
        cbTermsAgreement = findViewById(R.id.cb_terms_agreement)

        tvPrivacyPolicy = findViewById(R.id.tv_privacy_policy)
        btnSignUp = findViewById(R.id.btn_sign_up)
        tvSignIn = findViewById(R.id.tv_sign_in)
        btnGoogleSignUp = findViewById(R.id.btn_google_signup)
        btnFacebookSignUp = findViewById(R.id.btn_facebook_signup)
    }

    private fun setupClickListeners() {
        // Password visibility toggle
        ivPasswordToggle.setOnClickListener {
            togglePasswordVisibility(etPassword, ivPasswordToggle, isPasswordVisible)
            isPasswordVisible = !isPasswordVisible
        }

        // Confirm password visibility toggle
        ivConfirmPasswordToggle.setOnClickListener {
            togglePasswordVisibility(etConfirmPassword, ivConfirmPasswordToggle, isConfirmPasswordVisible)
            isConfirmPasswordVisible = !isConfirmPasswordVisible
        }

        // Terms of Service click
        tvTermsOfService.setOnClickListener {
            // TODO: Navigate to Terms of Service page
            showToast("Terms of Service clicked")
        }

        // Privacy Policy click
        tvPrivacyPolicy.setOnClickListener {
            // TODO: Navigate to Privacy Policy page
            showToast("Privacy Policy clicked")
        }

        // Sign Up button click
        btnSignUp.setOnClickListener {
            handleSignUp()
        }

        // Sign In link click
        tvSignIn.setOnClickListener {
            navigateToLogin()
        }

        // Google Sign Up click
        btnGoogleSignUp.setOnClickListener {
            handleGoogleSignUp()
        }

        // Facebook Sign Up click
        btnFacebookSignUp.setOnClickListener {
            handleFacebookSignUp()
        }
    }

    private fun togglePasswordVisibility(editText: EditText, imageView: ImageView, isVisible: Boolean) {
        if (isVisible) {
            // Hide password
            editText.transformationMethod = PasswordTransformationMethod()
            imageView.setImageResource(R.drawable.eye)
        } else {
            // Show password
            editText.transformationMethod = null
            imageView.setImageResource(R.drawable.eye_off)
        }
        // Move cursor to end
        editText.setSelection(editText.text.length)
    }

    private fun handleSignUp() {
        val fullName = etFullName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()
        val confirmPassword = etConfirmPassword.text.toString()
        val termsAccepted = cbTermsAgreement.isChecked

        if (validateInput(fullName, email, password, confirmPassword, termsAccepted)) {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    SupabaseClient.client.auth.signUpWith(Email) {
                        this.email = email
                        this.password = password
                        data = buildJsonObject {
                            put("full_name", fullName)
                        }
                    }
                    withContext(Dispatchers.Main) {
                        showToast("Signup successful! Check your email to verify.")
                        navigateToLogin()
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        showToast("Error: ${e.message}")
                    }
                }
            }
        }
    }

    private fun validateInput(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String,
        termsAccepted: Boolean
    ): Boolean {
        when {
            fullName.isEmpty() -> {
                etFullName.error = "Full name is required"
                etFullName.requestFocus()
                return false
            }
            email.isEmpty() -> {
                etEmail.error = "Email is required"
                etEmail.requestFocus()
                return false
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                etEmail.error = "Please enter a valid email address"
                etEmail.requestFocus()
                return false
            }
            password.isEmpty() -> {
                etPassword.error = "Password is required"
                etPassword.requestFocus()
                return false
            }
            password.length < 6 -> {
                etPassword.error = "Password must be at least 6 characters"
                etPassword.requestFocus()
                return false
            }
            confirmPassword.isEmpty() -> {
                etConfirmPassword.error = "Please confirm your password"
                etConfirmPassword.requestFocus()
                return false
            }
            password != confirmPassword -> {
                etConfirmPassword.error = "Passwords do not match"
                etConfirmPassword.requestFocus()
                return false
            }
            !termsAccepted -> {
                showToast("Please accept the Terms of Service and Privacy Policy")
                return false
            }
        }
        return true
    }

    private fun handleGoogleSignUp() {
        // TODO: Implement Google Sign Up
        showToast("Google Sign Up clicked")
    }

    private fun handleFacebookSignUp() {
        // TODO: Implement Facebook Sign Up
        showToast("Facebook Sign Up clicked")
    }

    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun setupBackPressedCallback() {
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                navigateToLogin()
            }
        }
        onBackPressedDispatcher.addCallback(this, callback)
    }

    override fun onBackPressed() {
        super.onBackPressed()
        navigateToLogin()
    }
}