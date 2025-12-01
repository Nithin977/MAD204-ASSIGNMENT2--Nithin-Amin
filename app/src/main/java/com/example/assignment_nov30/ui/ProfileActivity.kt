/**
 * Course: MAD204 - Assignment 2
 * Student: Your Full Name (A0019432)
 * Date: 2025-11-30
 * Description: MainActivity handles login validation and navigation to Dashboard.
 */
package com.example.assignment_nov30.ui

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.assignment_nov30.R
import com.example.assignment_nov30.data.Prefs

class ProfileActivity : AppCompatActivity() {

    private val TAG = "ProfileLifecycle"

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etAge: EditText
    private lateinit var etProgram: EditText
    private lateinit var btnEditSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContentView(R.layout.activity_profile)

        // Bind views
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etAge = findViewById(R.id.etAge)
        etProgram = findViewById(R.id.etProgram)
        btnEditSave = findViewById(R.id.btnEditSave)

        // Load saved data
        etName.setText(Prefs.getName(this))
        etEmail.setText(Prefs.getEmail(this))
        etAge.setText(Prefs.getAge(this).toString())
        etProgram.setText(Prefs.getProgram(this))

        btnEditSave.setOnClickListener {
            saveProfile()
        }
    }

    private fun saveProfile() {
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
            Toast.makeText(this, "Invalid email", Toast.LENGTH_SHORT).show()
            return
        }

        val age = try {
            ageStr.toInt()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Age must be a number", Toast.LENGTH_SHORT).show()
            return
        }

        // Save updated profile
        Prefs.updateProfile(this, name, email, age, program)

        Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show()
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy") }
}
