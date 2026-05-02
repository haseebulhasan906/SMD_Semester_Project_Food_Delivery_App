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
            val location = binding.locationInput.text.toString()
            val ownerName = binding.userNameInput.text.toString()
            val resturantName = binding.restaurantNameInput.text.toString()
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()

            when {
                //Empty Check
                ValidationUtils.isEmpty(location)->{
                    binding.locationInput.error = "Location Field is required"
                    binding.locationInput.requestFocus()
                }
                ValidationUtils.isEmpty(ownerName)->{
                    binding.userNameInput.error = "Username (Owner Name) Field is required"
                    binding.userNameInput.requestFocus()
                }
                ValidationUtils.isEmpty(resturantName)->{
                    binding.restaurantNameInput.error = "Resturant Name Field is required"
                    binding.restaurantNameInput.requestFocus()
                }
                ValidationUtils.isEmpty(email)->{
                    binding.emailInput.error = "Email filed is required"
                    binding.emailInput.requestFocus()
                }
                ValidationUtils.isEmpty(password)->{
                    binding.passwordInput.error = "Password Field is required"
                    binding.passwordInput.requestFocus()
                }
                //Validation
                !ValidationUtils.isValidEmail(email)->{
                    binding.emailInput.error = "Email format is incorrect"
                    binding.emailInput.requestFocus()
                }
                !ValidationUtils.isValidPassword(password)->{
                    binding.passwordInput.error = "Password : Min 8 chars, 1 Capital, 1 letter & 1 number"
                    binding.passwordInput.requestFocus()
                }
                else ->{
                    savetoPref(location,ownerName,resturantName,email,password)
                    startActivity(Intent(this, AdminDashboard::class.java))
                    finish()
                }
            }
        }
    }

    private fun savetoPref(
        location: String,
        ownerName: String,
        resturantName: String,
        email: String,
        password: String
    )
    {
        val sharedPrefs = getSharedPreferences("AdminPrefs", MODE_PRIVATE)
        with(sharedPrefs.edit())
        {
            putString("ADMIN_LOCATION", location)
            putString("ADMIN_NAME", ownerName)
            putString("ADMIN_RESTURANT_NAME", resturantName)
            putString("ADMIN_EMAIL", email)
            putString("ADMIN_PASSWORD", password)
            apply()
        }
    }
}
