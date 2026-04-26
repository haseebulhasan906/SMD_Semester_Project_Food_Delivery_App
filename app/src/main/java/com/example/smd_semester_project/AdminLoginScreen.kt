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
            startActivity(Intent(this, AdminDashboard::class.java))
        }
        binding.googleLogin.setOnClickListener {
            openSoialLine("https://www.google.com")
        }
        binding.facebookLogin.setOnClickListener {
            openSoialLine("https://www.facebook.com")
        }

    }
    private fun openSoialLine(uri: String)
    {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
        startActivity(intent)
    }
}
