/**
 * Course: MAD204 - Assignment 2
 * Student: Your Full Name (A0019432)
 * Date: 2025-11-30
 * Description: MainActivity handles login validation and navigation to Dashboard.
 */
package com.example.assignment_nov30.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.assignment_nov30.R
import com.example.assignment_nov30.data.Prefs

class DashboardActivity : AppCompatActivity() {

    private val tag = "DashboardLifecycle"

    private lateinit var tvWelcome: TextView
    private lateinit var btnProfile: Button
    private lateinit var btnCountries: Button
    private lateinit var btnSettings: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "onCreate")
        setContentView(R.layout.activity_dashboard)

        // Bind UI
        tvWelcome = findViewById(R.id.tvWelcome)
        btnProfile = findViewById(R.id.btnProfile)
        btnCountries = findViewById(R.id.btnCountries)
        btnSettings = findViewById(R.id.btnSettings)
        btnLogout = findViewById(R.id.btnLogout)

        // Load saved profile info from SharedPreferences
        val name = Prefs.getName(this)
        val email = Prefs.getEmail(this)

        tvWelcome.text = "Welcome, ${name ?: email ?: "User"}"

        // Navigation: Profile
        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Navigation: Countries
        btnCountries.setOnClickListener {
            startActivity(Intent(this, CountriesActivity::class.java))
        }

        // Navigation: Settings
        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // Logout
        btnLogout.setOnClickListener {
            Prefs.logout(this)
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "onDestroy")
    }
}
