package com.example.infoquest

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.infoquest.utils.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var ivPasswordToggle: ImageView
    private lateinit var cbRememberMe: CheckBox
    private lateinit var tvForgotPassword: TextView
    private lateinit var btnSignIn: Button
    private lateinit var tvSignUp: TextView
    private lateinit var btnGoogleLogin: ImageButton
    private lateinit var btnFacebookLogin: ImageButton

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        etEmail = findViewById(R.id.et_email)
        etPassword = findViewById(R.id.et_password)
        ivPasswordToggle = findViewById(R.id.iv_password_toggle)
        cbRememberMe = findViewById(R.id.cb_remember_me)
        tvForgotPassword = findViewById(R.id.tv_forgot_password)
        btnSignIn = findViewById(R.id.btn_sign_in)
        tvSignUp = findViewById(R.id.tv_sign_up)
        btnGoogleLogin = findViewById(R.id.btn_google_login)
        btnFacebookLogin = findViewById(R.id.btn_facebook_login)
    }

    private fun setupClickListeners() {
        // Password visibility toggle
        ivPasswordToggle.setOnClickListener {
            togglePasswordVisibility()
        }

        // Sign in button
        btnSignIn.setOnClickListener {
            handleSignIn()
        }


        // Forgot password link
        tvForgotPassword.setOnClickListener {
            handleForgotPassword()
        }

        // Sign up link
        tvSignUp.setOnClickListener {
            handleSignUp()
        }

        // Google login button
        btnGoogleLogin.setOnClickListener {
            handleGoogleLogin()
        }

        // Facebook login button
        btnFacebookLogin.setOnClickListener {
            handleFacebookLogin()
        }
    }

    private fun togglePasswordVisibility() {
        if (isPasswordVisible) {
            // Hide password
            etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            isPasswordVisible = false
        } else {
            // Show password
            etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            isPasswordVisible = true
        }
        // Move cursor to end of text
        etPassword.setSelection(etPassword.text.length)
    }

    private fun handleSignIn() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (validateInput(email, password)) {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    SupabaseClient.client.auth.signInWith(Email) {
                        this.email = email
                        this.password = password
                    }
                    withContext(Dispatchers.Main) {
                        showToast("Login successful!")
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        finish()
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        showToast("Login failed: ${e.message}")
                    }
                }
            }
        }
    }


    private fun handleForgotPassword() {
        // TODO: Implement forgot password flow
        showToast("Forgot password clicked")
    }

    private fun handleSignUp() {
        val intent = Intent(this, SignupActivity::class.java)
        startActivity(intent)
    }

    private fun handleGoogleLogin() {
        // TODO: Implement Google sign-in
        showToast("Google login clicked")
    }

    private fun handleFacebookLogin() {
        // TODO: Implement Facebook sign-in
        showToast("Facebook login clicked")
    }

    private fun validateInput(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            etEmail.requestFocus()
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Please enter a valid email address"
            etEmail.requestFocus()
            return false
        }

        if (password.isEmpty()) {
            etPassword.error = "Password is required"
            etPassword.requestFocus()
            return false
        }

        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            etPassword.requestFocus()
            return false
        }

        return true
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}