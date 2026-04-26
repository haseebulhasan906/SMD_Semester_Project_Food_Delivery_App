package com.example.smd_semester_project

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.smd_semester_project.databinding.ActivityAdminSingleFeedbackBinding

class AdminFeedbackAdapter(
    private val itemList: ArrayList<AdminFeedbackData>
) : RecyclerView.Adapter<AdminFeedbackAdapter.ItemViewHolder>() {
    class ItemViewHolder(val binding: ActivityAdminSingleFeedbackBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ActivityAdminSingleFeedbackBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = itemList[position]
        holder.binding.apply {
            customerName.text = item.customerName
            feedbackText.text = item.feedback
        }

    }
    override fun getItemCount(): Int = itemList.size
}