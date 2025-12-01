/**
 * Course: MAD204 - Assignment 2
 * Student: Your Full Name (A0019432)
 * Date: 2025-11-30
 * Description: MainActivity handles login validation and navigation to Dashboard.
 */
package com.example.assignment_nov30.data

import android.content.Context
import android.content.SharedPreferences

object Prefs {

    private const val PREF_NAME = "assignment_prefs"

    private const val KEY_IS_LOGGED_IN = "is_logged_in"
    private const val KEY_NAME = "name"
    private const val KEY_EMAIL = "email"
    private const val KEY_AGE = "age"
    private const val KEY_PROGRAM = "program"

    private const val KEY_DARK_MODE = "dark_mode"
    private const val KEY_NOTIFICATIONS = "notifications_enabled"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    // ---------------------- LOGIN ----------------------

    fun saveLogin(context: Context, email: String) {
        prefs(context).edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_EMAIL, email)
            .apply()
    }

    fun isLoggedIn(context: Context): Boolean =
        prefs(context).getBoolean(KEY_IS_LOGGED_IN, false)

    fun logout(context: Context) {
        prefs(context).edit()
            .clear()
            .apply()
    }

    // ---------------------- REGISTRATION ----------------------

    fun saveRegistration(
        context: Context,
        name: String,
        email: String,
        age: Int,
        program: String
    ) {
        prefs(context).edit()
            .putString(KEY_NAME, name)
            .putString(KEY_EMAIL, email)
            .putInt(KEY_AGE, age)
            .putString(KEY_PROGRAM, program)
            .apply()
    }

    // ---------------------- GETTERS ----------------------

    fun getName(context: Context): String? =
        prefs(context).getString(KEY_NAME, null)

    fun getEmail(context: Context): String? =
        prefs(context).getString(KEY_EMAIL, null)

    fun getAge(context: Context): Int =
        prefs(context).getInt(KEY_AGE, 0)

    fun getProgram(context: Context): String? =
        prefs(context).getString(KEY_PROGRAM, null)

    // ---------------------- UPDATE PROFILE ----------------------

    fun updateProfile(
        context: Context,
        name: String,
        email: String,
        age: Int,
        program: String
    ) {
        prefs(context).edit()
            .putString(KEY_NAME, name)
            .putString(KEY_EMAIL, email)
            .putInt(KEY_AGE, age)
            .putString(KEY_PROGRAM, program)
            .apply()
    }

    // ---------------------- SETTINGS ----------------------

    fun setDarkMode(context: Context, enabled: Boolean) {
        prefs(context).edit()
            .putBoolean(KEY_DARK_MODE, enabled)
            .apply()
    }

    fun isDarkMode(context: Context): Boolean =
        prefs(context).getBoolean(KEY_DARK_MODE, false)

    fun setNotifications(context: Context, enabled: Boolean) {
        prefs(context).edit()
            .putBoolean(KEY_NOTIFICATIONS, enabled)
            .apply()
    }

    fun isNotificationsEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_NOTIFICATIONS, true)
}
