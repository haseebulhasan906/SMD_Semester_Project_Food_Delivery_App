package com.example.smd_semester_project

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.smd_semester_project.databinding.ActivityAdminViewItemBinding

class AdminAll_ItemsAdapter(
    private val itemList: ArrayList<AdminItemData>
) : RecyclerView.Adapter<AdminAll_ItemsAdapter.ItemViewHolder>() {

    class ItemViewHolder(val binding: ActivityAdminViewItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding =
            ActivityAdminViewItemBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = itemList[position]
        holder.binding.apply {
            val oldWatcher = itemQuantity.tag as? TextWatcher
            itemQuantity.removeTextChangedListener(oldWatcher)

            itemName.text = item.itemName
            itemPrice.text = item.itemPrice
            itemImage.setImageResource(item.itemImage)
            resturantName.text = item.itemResturantName
            itemQuantity.setText(item.itemQuantity.toString())

            plusBtn.setOnClickListener {
                item.itemQuantity++
                itemQuantity.setText(item.itemQuantity.toString())
            }
            minusBtn.setOnClickListener {
                if (item.itemQuantity > 1) {
                    item.itemQuantity--
                    itemQuantity.setText(item.itemQuantity.toString())
                }
            }
            val watcher = object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    val newQuantity = s.toString().toIntOrNull() ?: 0
                    if (newQuantity != item.itemQuantity) {
                        item.itemQuantity = newQuantity
                    }

                }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            }
            itemQuantity.tag = watcher
            itemQuantity.addTextChangedListener(watcher)

            deleteItem.setOnClickListener {
                val currentPosition = holder.adapterPosition
                if (currentPosition != RecyclerView.NO_POSITION) {
                    itemList.removeAt(currentPosition)
                    notifyItemRemoved(currentPosition)
                    notifyItemRangeChanged(currentPosition, itemList.size)
                }
            }
        }
    }

    override fun getItemCount(): Int = itemList.size
}