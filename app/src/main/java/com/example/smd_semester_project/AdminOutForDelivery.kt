package com.example.smd_semester_project

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.add
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.smd_semester_project.databinding.ActivityAdminOutForDeliveryBinding

class AdminOutForDelivery : AppCompatActivity() {
    private val binding by lazy {
        ActivityAdminOutForDeliveryBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.header.headerTitle.text = "Out For Delivery"
        binding.header.headerIcon.setImageResource(R.drawable.ic_back_arrow)
        binding.header.headerIcon.setOnClickListener { finish() }

        val itemList = ArrayList<AdminDeliveryData>()
        itemList.add(AdminDeliveryData("Ali", true))
        itemList.add(AdminDeliveryData("Haseeb", false))

        if (itemList.isEmpty()) {
            binding.emptyStateText.visibility = View.VISIBLE
            binding.orderList.visibility = View.GONE
        } else {
            binding.emptyStateText.visibility = View.GONE
            binding.orderList.visibility = View.VISIBLE
        }

        val adapter = AdminDeliveryDataAdapter(itemList)
        binding.orderList.layoutManager = LinearLayoutManager(this)
        binding.orderList.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}