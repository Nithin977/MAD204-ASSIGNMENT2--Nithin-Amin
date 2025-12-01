/**
 * Course: MAD204 - Assignment 2
 * Student: Your Full Name (A0019432)
 * Date: 2025-11-30
 * Description: MainActivity handles login validation and navigation to Dashboard.
 */
package com.example.assignment_nov30.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.assignment_nov30.R
import com.example.assignment_nov30.data.Prefs

class RegistrationActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etAge: EditText
    private lateinit var etProgram: EditText
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)  // make sure filename matches!

        // Bind UI elements
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etAge = findViewById(R.id.etAge)
        etProgram = findViewById(R.id.etProgram)
        btnSubmit = findViewById(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            handleRegistration()
        }
    }

    private fun handleRegistration() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val ageStr = etAge.text.toString().trim()
        val program = etProgram.text.toString().trim()

        // Validation
        if (name.isEmpty() || email.isEmpty() || ageStr.isEmpty() || program.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
            return
        }

        if (!email.contains("@")) {
            Toast.makeText(this, "Invalid email format", Toast.LENGTH_SHORT).show()
            return
        }

        val age = try {
            ageStr.toInt()
        } catch (e: Exception) {
            Toast.makeText(this, "Age must be a number", Toast.LENGTH_SHORT).show()
            return
        }

        if (age <= 0) {
            Toast.makeText(this, "Age must be greater than 0", Toast.LENGTH_SHORT).show()
            return
        }

        // Save into SharedPreferences
        Prefs.saveRegistration(this, name, email, age, program)

        Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_SHORT).show()
        finish()  // Back to LoginActivity
    }
}
