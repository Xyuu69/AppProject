package com.hadezacademy.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.hadezacademy.models.User

class AuthManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("hadez_auth", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val KEY_USER = "user"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_TOKEN = "token"
    }

    // Mock users untuk demo
    private val mockUsers = mapOf(
        "admin" to User(
            id = "1",
            username = "admin",
            email = "admin@hadezacademy.com",
            fullName = "Administrator",
            role = "admin",
            memberType = "",
            profileImage = "",
            createdAt = System.currentTimeMillis()
        ),
        "member" to User(
            id = "2",
            username = "member",
            email = "member@hadezacademy.com",
            fullName = "Member Premium",
            role = "member",
            memberType = "premium",
            profileImage = "",
            createdAt = System.currentTimeMillis()
        )
    )

    fun login(username: String, password: String): Boolean {
        // Mock authentication - hanya check username dan password
        val isValid = (username == "admin" && password == "admin") || 
                      (username == "member" && password == "member")
        
        if (isValid) {
            val user = mockUsers[username] ?: return false
            saveUser(user)
            prefs.edit().putBoolean(KEY_IS_LOGGED_IN, true).apply()
            return true
        }
        return false
    }

    fun register(username: String, email: String, fullName: String, password: String): Boolean {
        // Mock registration
        if (mockUsers.containsKey(username)) {
            return false // User sudah ada
        }

        val newUser = User(
            id = System.currentTimeMillis().toString(),
            username = username,
            email = email,
            fullName = fullName,
            role = "member",
            memberType = "regular",
            profileImage = "",
            createdAt = System.currentTimeMillis()
        )

        saveUser(newUser)
        prefs.edit().putBoolean(KEY_IS_LOGGED_IN, true).apply()
        return true
    }

    fun logout() {
        prefs.edit().apply {
            remove(KEY_USER)
            remove(KEY_IS_LOGGED_IN)
            remove(KEY_TOKEN)
        }.apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getCurrentUser(): User? {
        val json = prefs.getString(KEY_USER, null) ?: return null
        return try {
            gson.fromJson(json, User::class.java)
        } catch (e: Exception) {
            null
        }
    }

    fun saveUser(user: User) {
        val json = gson.toJson(user)
        prefs.edit().putString(KEY_USER, json).apply()
    }

    fun isAdmin(): Boolean {
        return getCurrentUser()?.role == "admin"
    }

    fun isMember(): Boolean {
        return getCurrentUser()?.role == "member"
    }

    fun isPremium(): Boolean {
        return getCurrentUser()?.memberType == "premium"
    }
}
