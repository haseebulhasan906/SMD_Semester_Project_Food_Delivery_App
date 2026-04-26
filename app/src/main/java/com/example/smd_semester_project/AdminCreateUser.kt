package com.example.smd_semester_project

import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.MotionEvent
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.smd_semester_project.databinding.ActivityAdminCreateUserBinding

class AdminCreateUser : AppCompatActivity() {
    private val binding by lazy { ActivityAdminCreateUserBinding.inflate(layoutInflater) }
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.backBtn.setOnClickListener { finish() }

        binding.adminPassword.setOnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_UP && event.rawX >= (binding.adminPassword.right - binding.adminPassword.compoundDrawables[2].bounds.width())) {
                togglePassword()
                true
            } else false
        }

        binding.createUserBtn.setOnClickListener {
            if (validateFields()) {
                hideKeyboard()
                Toast.makeText(this, "Admin Created Successfully!", Toast.LENGTH_SHORT).show()
                // Backend call here
            }
        }
    }

    private fun togglePassword() {
        isPasswordVisible = !isPasswordVisible
        binding.adminPassword.transformationMethod = if (isPasswordVisible) HideReturnsTransformationMethod.getInstance() else PasswordTransformationMethod.getInstance()
        binding.adminPassword.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_lock, 0, if (isPasswordVisible) R.drawable.ic_eye_on else R.drawable.ic_eye_off, 0)
        binding.adminPassword.setSelection(binding.adminPassword.text.length)
    }

    private fun validateFields(): Boolean {
        val name = binding.adminName.text.toString().trim()
        val email = binding.adminEmail.text.toString().trim()
        val pass = binding.adminPassword.text.toString().trim()

        return when {
            name.isEmpty() -> { showToast("Name is required"); false }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> { showToast("Invalid Email"); false }
            pass.length < 8 -> { showToast("Password min 8 chars"); false }
            else -> true
        }
    }

    private fun showToast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(currentFocus?.windowToken, 0)
    }
}