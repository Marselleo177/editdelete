package com.ppb.genap2024.k2latihanapi.session

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private var prefs: SharedPreferences =
        context.getSharedPreferences(
            "AppPrefs",
            Context.MODE_PRIVATE
        )

    // TAMBAHKAN INI: Agar tidak error saat dipanggil di ViewModel
    fun saveAuthToken(accessToken: String) {
        val editor = prefs.edit()
        editor.putString("USER_TOKEN", accessToken)
        editor.apply()
    }

    fun saveUser(accessToken: String, userName: String, userEmail: String) {
        val editor = prefs.edit()
        editor.putString("USER_TOKEN", accessToken)
        editor.putString("USER_NAME", userName)
        editor.putString("USER_EMAIL", userEmail)
        editor.apply()
    }

    fun getAuthToken(): String? {
        return prefs.getString("USER_TOKEN", null)
    }

    fun getUserName(): String? {
        return prefs.getString("USER_NAME", null)
    }

    fun getUserMail(): String? {
        return prefs.getString("USER_EMAIL", null)
    }

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}