package com.example.smd_semester_project

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smd_semester_project.databinding.ActivityAdminDashboardBinding

class AdminDashboard : AppCompatActivity() {

    private lateinit var binding : ActivityAdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.adminDashboardScreen) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.stats.pendingValue.text = "50"
        binding.stats.completedValue.text = "15"
        binding.stats.earningValue.text = "100$"

        val menuItems = listOf(
            AdminDashboardItem("Add Menu", R.drawable.ic_plus_circle_red),
            AdminDashboardItem("All Items Menu", R.drawable.ic_eye_on),
            AdminDashboardItem("Out For Delivery", R.drawable.ic_route),
            AdminDashboardItem("Feedback", R.drawable.ic_message),
            AdminDashboardItem("Profile", R.drawable.ic_user_red),
            AdminDashboardItem("Money On Hold", R.drawable.ic_currency_dollar),
            AdminDashboardItem("Create New User", R.drawable.ic_add_user),
            AdminDashboardItem("Log Out", R.drawable.ic_plus_circle_red),
            )
        val adapter = AdminDashboardAdapter(menuItems)
        binding.adminActions.adapter = adapter

    }
}