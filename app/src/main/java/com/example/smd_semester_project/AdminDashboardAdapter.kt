package com.example.smd_semester_project

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.smd_semester_project.databinding.AdminActionButtonBinding

class AdminDashboardAdapter(private val items: List<AdminDashboardItem>) :
    RecyclerView.Adapter<AdminDashboardAdapter.MenuViewHolder>() {

    class MenuViewHolder(val binding: AdminActionButtonBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = AdminActionButtonBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MenuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = items[position]
        val context = holder.itemView.context

        holder.binding.menuText.text = item.title
        holder.binding.menuIcon.setImageResource(item.icon)
        holder.itemView.setOnClickListener {
            val intent = when (item.title) {
                "Add Menu" -> Intent(context, AdminAddItem::class.java)
                "All Items Menu" -> Intent(context, AdminAll_Items::class.java)
                "Out For Delivery" -> Intent(context, AdminOutForDelivery::class.java)
                "Feedback" -> Intent(context, AdminFeedback::class.java)
                "Profile" -> Intent(context, AdminProfile::class.java)
                "Create New User" -> Intent(context, AdminCreateUser::class.java)
                "Log Out" -> {
                    val loginIntent = Intent(context, AdminLoginScreen::class.java)
                    loginIntent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    loginIntent // Return this intent to the 'when' block
                }
                else -> null
            }

            if(intent != null)
            {
                context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}