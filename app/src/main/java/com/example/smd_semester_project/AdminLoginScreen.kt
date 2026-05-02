package com.example.smd_semester_project

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smd_semester_project.databinding.ActivityAdminLoginScreenBinding
import kotlin.jvm.java

class AdminLoginScreen : AppCompatActivity() {

    private lateinit var binding: ActivityAdminLoginScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        binding = ActivityAdminLoginScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.adminLoginScreen) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.noAccountText.setOnClickListener {
            startActivity(Intent(this, AdminSignupScreen::class.java))
        }
        binding.loginBtn.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()
            when {
                ValidationUtils.isEmpty(email)->{
                    binding.emailInput.error = "Email filed is required"
                    binding.emailInput.requestFocus()
                }

                ValidationUtils.isEmpty(password)->{
                    binding.passwordInput.error = "Password Field is required"
                    binding.passwordInput.requestFocus()
                }

                !ValidationUtils.isValidEmail(email)->{
                    binding.emailInput.error = "Email format is incorrect"
                    binding.emailInput.requestFocus()
                }
                !ValidationUtils.isValidEmail(email)->{
                    binding.passwordInput.error = "Password : Min 8 chars, 1 Capital, 1 letter & 1 number"
                    binding.passwordInput.requestFocus()
                }
                else ->{
                    savetoPref(email,password)
                    startActivity(Intent(this, AdminDashboard::class.java))
                    finish()
                }
            }
        }
        binding.googleLogin.setOnClickListener {
            openSocialLink("https://www.google.com")
        }
        binding.facebookLogin.setOnClickListener {
            openSocialLink("https://www.facebook.com")
        }

    }
    private fun openSocialLink(uri: String)
    {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
        startActivity(intent)
    }
    private fun savetoPref(email: String, password:String)
    {
        val sharedPrefs = getSharedPreferences("AdminPrefs",MODE_PRIVATE)
        with(sharedPrefs.edit())
        {
            putString("ADMIN_EMAIL",email)
            putString("ADMIN_PASSWORD",password)
            apply()
        }
    }
}
