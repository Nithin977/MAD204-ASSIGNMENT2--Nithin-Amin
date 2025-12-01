package com.example.assignment_nov30.ui

import android.os.Bundle
import android.widget.CheckBox
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.assignment_nov30.R
import com.example.assignment_nov30.data.Prefs

class SettingsActivity : AppCompatActivity() {

    private lateinit var switchDarkMode: Switch
    private lateinit var cbNotifications: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)  // ensure file name matches

        switchDarkMode = findViewById(R.id.switchDarkMode)
        cbNotifications = findViewById(R.id.cbNotifications)

        // Load saved settings
        switchDarkMode.isChecked = Prefs.isDarkMode(this)
        cbNotifications.isChecked = Prefs.isNotificationsEnabled(this)

        // Dark Mode toggle
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            Prefs.setDarkMode(this, isChecked)

            // Apply theme change
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        // Notification toggle
        cbNotifications.setOnCheckedChangeListener { _, isChecked ->
            Prefs.setNotifications(this, isChecked)
        }
    }
}
