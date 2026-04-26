package com.example.smd_semester_project

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smd_semester_project.databinding.ActivityAdminSignupScreenBinding

class AdminSignupScreen : AppCompatActivity() {

    private lateinit var binding: ActivityAdminSignupScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        binding = ActivityAdminSignupScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.adminSignupScreen) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.haveAccountText.setOnClickListener {
            val intent = Intent(this, AdminLoginScreen::class.java)
            startActivity(intent)
            finish()
        }
        binding.SignupBtn.setOnClickListener {
            startActivity(Intent(this,AdminDashboard::class.java))
            finish()
        }
    }
}
