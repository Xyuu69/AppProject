package com.hadezacademy.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.hadezacademy.R
import com.hadezacademy.fragments.CompetitionFragment
import com.hadezacademy.fragments.ModuleFragment
import com.hadezacademy.fragments.NewsFragment
import com.hadezacademy.fragments.ProfileFragment
import com.hadezacademy.fragments.QuestionsFragment
import com.hadezacademy.fragments.ResearchFragment
import com.hadezacademy.fragments.SettingsFragment
import com.hadezacademy.fragments.CertificatesFragment
import com.hadezacademy.utils.AuthManager

class MainActivity : AppCompatActivity() {

    private lateinit var authManager: AuthManager
    private lateinit var btnLogout: MaterialButton

    // Buttons di sidebar
    private lateinit var btnNews: MaterialButton
    private lateinit var btnResearch: MaterialButton
    private lateinit var btnModules: MaterialButton
    private lateinit var btnCompetition: MaterialButton
    private lateinit var btnQuestions: MaterialButton
    private lateinit var btnCertificates: MaterialButton
    private lateinit var btnSettings: MaterialButton
    private lateinit var btnProfile: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        authManager = AuthManager(this)

        // Check if user is logged in
        if (!authManager.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        initViews()
        setupListeners()

        // Load default fragment (News)
        if (savedInstanceState == null) {
            loadFragment(NewsFragment())
        }
    }

    private fun initViews() {
        btnNews = findViewById(R.id.btn_sidebar_news)
        btnResearch = findViewById(R.id.btn_sidebar_research)
        btnModules = findViewById(R.id.btn_sidebar_modules)
        btnCompetition = findViewById(R.id.btn_sidebar_competition)
        btnQuestions = findViewById(R.id.btn_sidebar_questions)
        btnCertificates = findViewById(R.id.btn_sidebar_certificates)
        btnSettings = findViewById(R.id.btn_sidebar_settings)
        btnProfile = findViewById(R.id.btn_sidebar_profile)
        btnLogout = findViewById(R.id.btn_logout)
    }

    private fun setupListeners() {
        btnNews.setOnClickListener {
            loadFragment(NewsFragment())
            animateButtonClick(btnNews)
        }

        btnResearch.setOnClickListener {
            loadFragment(ResearchFragment())
            animateButtonClick(btnResearch)
        }

        btnModules.setOnClickListener {
            loadFragment(ModuleFragment())
            animateButtonClick(btnModules)
        }

        btnCompetition.setOnClickListener {
            loadFragment(CompetitionFragment())
            animateButtonClick(btnCompetition)
        }

        btnQuestions.setOnClickListener {
            loadFragment(QuestionsFragment())
            animateButtonClick(btnQuestions)
        }

        btnCertificates.setOnClickListener {
            loadFragment(CertificatesFragment())
            animateButtonClick(btnCertificates)
        }

        btnSettings.setOnClickListener {
            loadFragment(SettingsFragment())
            animateButtonClick(btnSettings)
        }

        btnProfile.setOnClickListener {
            loadFragment(ProfileFragment())
            animateButtonClick(btnProfile)
        }

        btnLogout.setOnClickListener {
            authManager.logout()
            Toast.makeText(this, "Logout berhasil", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun animateButtonClick(button: MaterialButton) {
        val animation = android.view.animation.AnimationUtils.loadAnimation(
            this,
            R.anim.button_scale_up
        )
        button.startAnimation(animation)
    }
}
