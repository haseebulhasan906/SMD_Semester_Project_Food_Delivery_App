package com.example.smd_semester_project

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.smd_semester_project.databinding.ActivityAdminFeedbackBinding

class AdminFeedback : AppCompatActivity() {
    private val binding by lazy {
        ActivityAdminFeedbackBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.header.headerTitle.text = "Feedback"
        binding.header.headerIcon.setImageResource(R.drawable.ic_back_arrow)
        binding.header.headerIcon.setOnClickListener { finish() }

        val itemList = ArrayList<AdminFeedbackData>()
        itemList.add(
            AdminFeedbackData(
                "Haseeb",
                "This is very good resturant. I like their food especially the biryani, pizza, pasta and loaded fries.\n" +
                        "Want to order again from this lovely Resturant"
            )
        )
        itemList.add(
            AdminFeedbackData(
                "Ali",
                "This is very good resturant. I like their food especially the biryani, pizza, pasta and loaded fries.\n"
            )
        )

        if (itemList.isEmpty()) {
            binding.emptyStateText.visibility = android.view.View.VISIBLE
            binding.feedbackList.visibility = android.view.View.GONE
        } else {
            binding.emptyStateText.visibility = android.view.View.GONE
            binding.feedbackList.visibility = android.view.View.VISIBLE
        }

        val adapter = AdminFeedbackAdapter(itemList)
        binding.feedbackList.layoutManager = LinearLayoutManager(this)
        binding.feedbackList.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}