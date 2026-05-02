package com.example.smd_semester_project

object ValidationUtils {

    fun isValidPassword(password: String): Boolean {
        val passwordPattern = "^ (?=.*[0-9]) (?=.*[a-z]) (?=.*[A-Z]) (?=.*[@#$%^&+=!]) (?=\\S+$).{8,}$"
        return password.matches(passwordPattern.toRegex())
    }
    fun isEmpty(input:String): Boolean{
        return input.trim().isEmpty()
    }
    fun isValidEmail(email: String): Boolean =
        android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()

    fun isValidPhone(phone: String): Boolean =
        phone.length == 11 && phone.all { it.isDigit() }
}
