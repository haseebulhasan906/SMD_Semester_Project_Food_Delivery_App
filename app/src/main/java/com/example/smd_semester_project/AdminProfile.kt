package com.example.smd_semester_project

import android.os.Bundle
import android.os.PersistableBundle
import android.text.InputType
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.smd_semester_project.databinding.ActivityAdminProfileBinding

class AdminProfile : AppCompatActivity() {
    private val binding by lazy {
        ActivityAdminProfileBinding.inflate(layoutInflater)
    }

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            binding.selectedImageView.visibility = android.view.View.VISIBLE
            Glide.with(this)
                .load(uri) // Gallery se mila hua URI
                .placeholder(R.drawable.ic_loading) // Load hote waqt kya dikhaye
                .error(R.drawable.ic_error) // Agar error aaye
                .centerCrop() // Image ko box mein fit karna
                .into(binding.selectedImageView)

        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.header.headerTitle.text = "Admin Profile"
        binding.header.headerIcon.setImageResource(R.drawable.ic_back_arrow)
        binding.header.headerIcon.setOnClickListener { finish() }

        val locations = arrayOf(
            "Faisalabad",
            "Lahore",
            "Karachi",
            "Hyderabad",
            "Multan",
            "Peshawar",
            "Islamabad",
            "Quetta",
            "Rawalpindi",
            "Sialkot",
            "Gujranwala",
            "Bahawalpur"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, locations)
        binding.locationAutocomplete.setAdapter(adapter)

        setupProfileCards()
        handlePasswordVisibility()
        setupEditListeners()

        binding.selectImageText.setOnClickListener {
            pickImage.launch("image/*")
        }
        binding.saveInfoButton.setOnClickListener {
            saveProfileData()
        }
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
    private var selectedImageUri: android.net.Uri? = null

    override fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
        super.onSaveInstanceState(outState, outPersistentState)
        outState.putParcelable("image_uri", selectedImageUri)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        selectedImageUri = savedInstanceState.getParcelable("image_uri")
        if (selectedImageUri != null) {
            binding.selectedImageView.visibility = android.view.View.VISIBLE
            binding.selectedImageView.setImageURI(selectedImageUri)
        }
    }

    private fun setupProfileCards() {
        binding.apply {
            profileName.profileLabel.text = "Name"
            profileAddress.profileLabel.text = "Address"
            profileEmail.profileLabel.text = "Email"
            profilePhone.profileLabel.text = "Phone"
            profilePassword.profileLabel.text = "Password"

            profilePassword.profileValue.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            profilePassword.eyeIcon.visibility = android.view.View.VISIBLE
        }
    }

    private fun handlePasswordVisibility() {
        var showPassword = false
        binding.profilePassword.eyeIcon.setOnClickListener {
            showPassword = !showPassword
            if (showPassword) {
                binding.profilePassword.profileValue.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
                binding.profilePassword.eyeIcon.setImageResource(R.drawable.ic_eye_on_grey)
            } else {
                binding.profilePassword.profileValue.transformationMethod =
                    PasswordTransformationMethod.getInstance()
                binding.profilePassword.eyeIcon.setImageResource(R.drawable.ic_eye_off_grey)
            }
            binding.profilePassword.profileValue.setSelection(binding.profilePassword.profileValue.text.length)

        }
    }

    private fun setupEditListeners() {
        binding.apply {
            profileName.editIcon.setOnClickListener { toggleField(profileName.profileValue) }
            profileAddress.editIcon.setOnClickListener { toggleField(profileAddress.profileValue) }
            profileEmail.editIcon.setOnClickListener { toggleField(profileEmail.profileValue) }
            profilePhone.editIcon.setOnClickListener { toggleField(profilePhone.profileValue) }
            profilePassword.editIcon.setOnClickListener { toggleField(profilePassword.profileValue) }
        }
    }

    private fun toggleField(editText: EditText) {
        editText.isEnabled = !editText.isEnabled
        if (editText.isEnabled) {
            editText.requestFocus()

            val imm =
                getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.showSoftInput(editText, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT)

            Toast.makeText(this, "Edit Mode Enabled", Toast.LENGTH_SHORT).show()
        }
    }

    private fun saveProfileData() {
        val name = binding.profileName.profileValue.text.toString()
        val email = binding.profileEmail.profileValue.text.toString()
        val location = binding.locationAutocomplete.text.toString()
        val address = binding.profileAddress.profileValue.text.toString()
        val phone = binding.profilePhone.profileValue.text.toString()
        val password = binding.profilePassword.profileValue.text.toString()

        if (name.isEmpty() || email.isEmpty() || location.isEmpty() || address.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please Fill all the fields", Toast.LENGTH_SHORT).show()
            return
        }
        if (!ValidationUtils.isValidEmail(email)) {
            binding.profileEmail.profileValue.error = "Invalid Email"
            return
        }
        if (!ValidationUtils.isValidPhone(phone)) {
            binding.profilePhone.profileValue.error = "Invalid Phone (11 digits)"
            return
        }
        else {
            // Backend (Firebase) logic (here)
            Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show()
            disableAllFields()
        }
        hideKeyboard()
    }

    private fun disableAllFields() {
        binding.apply {
            profileName.profileValue.isEnabled = false
            profileAddress.profileValue.isEnabled = false
            profileEmail.profileValue.isEnabled = false
            profilePhone.profileValue.isEnabled = false
            profilePassword.profileValue.isEnabled = false
        }

    }

    private fun hideKeyboard() {
        val view = this.currentFocus
        if (view != null) {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    private fun loadProfileData()
    {
        val sharedPrefs = getSharedPreferences("AdminPrefs",MODE_PRIVATE)
        val adminLocation = sharedPrefs.getString("ADMIN_LOCATION", "No Location")
        val adminName = sharedPrefs.getString("ADMIN_NAME", "No Admin Name")
        val resturantName = sharedPrefs.getString("ADMIN_RESTURANT_NAME", "No Resturant Name")
        val adminEmail = sharedPrefs.getString("ADMIN_EMAIL", "No Email")
        val adminPassword = sharedPrefs.getString("ADMIN_PASSWORD", "No Password")

    }
}