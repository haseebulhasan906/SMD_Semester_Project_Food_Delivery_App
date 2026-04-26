package com.example.smd_semester_project

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.smd_semester_project.databinding.ActivityAdminDeliveryItemBinding

class AdminDeliveryDataAdapter(
    private val itemList: ArrayList<AdminDeliveryData>
) : RecyclerView.Adapter<AdminDeliveryDataAdapter.ItemViewHolder>() {
    class ItemViewHolder(val binding: ActivityAdminDeliveryItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ActivityAdminDeliveryItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = itemList[position]
        UpdateUI(holder, item)
        holder.binding.deliveryStatus.setOnClickListener {
            item.isDelivered = !item.isDelivered
            notifyItemChanged(position)
        }
    }

    private fun UpdateUI(holder: ItemViewHolder, item: AdminDeliveryData) {
        val context = holder.itemView.context
        val colorRes = if (item.isDelivered) R.color.light_green else R.color.back_color
        val statusText = if (item.isDelivered) "Received" else "Not Received"
        val iconRes = if (item.isDelivered) R.drawable.ic_circle_green else R.drawable.ic_circle_red

        holder.binding.apply {
            customerName.text = item.customerName
            paymentStatus.text = statusText
            paymentStatus.setTextColor(ContextCompat.getColor(context, colorRes))
            deliveryStatus.setImageResource(iconRes)
        }
    }

    override fun getItemCount(): Int = itemList.size
}

