package com.example.smd_semester_project

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.smd_semester_project.databinding.ActivityAdminAllItemsBinding

class AdminAll_Items : AppCompatActivity() {
    private val binding by lazy {
        ActivityAdminAllItemsBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.header.headerTitle.text = "All Items"
        binding.header.headerIcon.setImageResource(R.drawable.ic_back_arrow)
        binding.header.headerIcon.setOnClickListener { finish() }

        val itemList = ArrayList<AdminItemData>()
        itemList.add(AdminItemData("Large Pizza", "$ 35", R.drawable.ic_logo, "Our Resturant", 10))
        itemList.add(AdminItemData("Biryani", "$ 15", R.drawable.ic_logo, "Our Resturant", 15))
        if (itemList.isEmpty()) {
            binding.emptyStateText.visibility = android.view.View.VISIBLE
            binding.itemList.visibility = android.view.View.GONE
        } else {
            binding.emptyStateText.visibility = android.view.View.GONE
            binding.itemList.visibility = android.view.View.VISIBLE
        }

        val adapter = AdminAll_ItemsAdapter(itemList)
        binding.itemList.layoutManager = LinearLayoutManager(this)
        binding.itemList.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}