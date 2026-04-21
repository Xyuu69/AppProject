package com.hadezacademy.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.hadezacademy.R
import com.hadezacademy.utils.AuthManager

class SplashActivity : AppCompatActivity() {

    private lateinit var authManager: AuthManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        authManager = AuthManager(this)

        // Delay 2 detik sebelum pindah ke activity berikutnya
        Handler(Looper.getMainLooper()).postDelayed({
            if (authManager.isLoggedIn()) {
                // User sudah login, buka MainActivity
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                // User belum login, buka LoginActivity
                startActivity(Intent(this, LoginActivity::class.java))
            }
            finish()
        }, 2000)
    }
}
