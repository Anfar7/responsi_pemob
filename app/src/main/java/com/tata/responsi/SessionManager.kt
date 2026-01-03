package com.tata.responsi

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val pref: SharedPreferences =
        context.getSharedPreferences("USER_PREF", Context.MODE_PRIVATE)

    fun saveUser(username: String, email: String, password: String) {
        pref.edit()
            .putString("USERNAME", username)
            .putString("EMAIL", email)
            .putString("PASSWORD", password)
            .putBoolean("LOGIN", true)
            .apply()
    }

    fun login(username: String, password: String): Boolean {
        val u = pref.getString("USERNAME", null)
        val p = pref.getString("PASSWORD", null)

        return if (u == username && p == password) {
            pref.edit().putBoolean("LOGIN", true).apply()
            true
        } else false
    }

    fun isLogin(): Boolean =
        pref.getBoolean("LOGIN", false)

    fun logout() {
        pref.edit().clear().apply()
    }
}
