package com.example.smd_semester_project

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smd_semester_project.databinding.ActivityAdminAddItemBinding
import com.example.smd_semester_project.databinding.ActivityItemIngredientBinding

class AdminAddItem : AppCompatActivity() {

    private lateinit var binding: ActivityAdminAddItemBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.header.headerTitle.text = "Add Item"
        binding.header.headerIcon.setImageResource(R.drawable.ic_back_arrow)
        binding.header.headerIcon.setOnClickListener {
            finish()
        }
        addIngredientField()

        binding.addItem.setOnClickListener {
            Toast.makeText(this, "Item Added Successfully", Toast.LENGTH_SHORT).show()
        }
    }

    private fun addIngredientField() {
        val ingredientBinding = ActivityItemIngredientBinding.inflate(layoutInflater)
        binding.ingredientContainer.addView(ingredientBinding.root)
        val editText = ingredientBinding.ingredientEditText

        editText.requestFocus()
        editText.setOnEditorActionListener { editText, actionId, event ->
            val isEnterPressed =
                actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE ||
                        (event != null && event.keyCode == android.view.KeyEvent.KEYCODE_ENTER)
            if (isEnterPressed) {
                val text = editText.text.toString().trim()
                if (text.isNotEmpty()) {
                    addIngredientField()
                }
                true
            } else {
                false
            }
        }
    }

}