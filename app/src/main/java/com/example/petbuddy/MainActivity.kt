package com.example.petbuddy

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    // Views
    private lateinit var tvGreeting: TextView
    private lateinit var tvTotalPets: TextView
    private lateinit var tvUpcomingCare: TextView
    private lateinit var tvHealthCheck: TextView
    private lateinit var menuPetData: com.google.android.material.card.MaterialCardView
    private lateinit var menuCare: com.google.android.material.card.MaterialCardView
    private lateinit var menuHealth: com.google.android.material.card.MaterialCardView
    private lateinit var menuProfile: com.google.android.material.card.MaterialCardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = Firebase.auth

        // Check if user is logged in, if not redirect to Login
        checkUserAuthentication()
        initViews()
        setupClickListeners()
        setupUI()
    }

    private fun checkUserAuthentication() {
        val currentUser = auth.currentUser

        if (currentUser == null) {
            // User not logged in, redirect to LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun initViews() {
        tvGreeting = findViewById(R.id.tvGreeting)
        tvTotalPets = findViewById(R.id.tvTotalPets)
        tvUpcomingCare = findViewById(R.id.tvUpcomingCare)
        tvHealthCheck = findViewById(R.id.tvHealthCheck)
        menuPetData = findViewById(R.id.menuPetData)
        menuCare = findViewById(R.id.menuCare)
        menuHealth = findViewById(R.id.menuHealth)
        menuProfile = findViewById(R.id.menuProfile)
    }

    private fun setupClickListeners() {
        // Menu items
        menuPetData.setOnClickListener {
            Toast.makeText(this, "Data Hewan - Fitur akan datang", Toast.LENGTH_SHORT).show()
        }

        menuCare.setOnClickListener {
            Toast.makeText(this, "Perawatan - Fitur akan datang", Toast.LENGTH_SHORT).show()
        }

        menuHealth.setOnClickListener {
            Toast.makeText(this, "Kesehatan - Fitur akan datang", Toast.LENGTH_SHORT).show()
        }

        menuProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupUI() {
        // Set user greeting
        val currentUser = auth.currentUser
        val userName = currentUser?.email?.split("@")?.get(0) ?: "PetLovers"
        tvGreeting.text = "Halo, $userName!"

        // Set stats (you can fetch real data here later)
        tvTotalPets.text = "2"
        tvUpcomingCare.text = "3"
        tvHealthCheck.text = "1"
    }

    // HAPUS onCreateOptionsMenu dan onOptionsItemSelected untuk menghilangkan menu titik tiga

    // Handle back button to exit app
    override fun onBackPressed() {
        // Exit app when back button is pressed from dashboard
        finishAffinity()
    }
}