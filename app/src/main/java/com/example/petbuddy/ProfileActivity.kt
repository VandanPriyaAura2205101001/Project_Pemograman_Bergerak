package com.example.petbuddy

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class ProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var ivProfile: ImageView
    private lateinit var tvFullName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvPhone: TextView
    private lateinit var btnLogout: Button
    private lateinit var btnBack: ImageButton
    private lateinit var btnEditProfile: Button // TAMBAH INI

    // Firestore database
    private val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        auth = Firebase.auth

        initViews()
        setupUserInfo()
        setupClickListeners()
    }

    private fun initViews() {
        ivProfile = findViewById(R.id.ivProfile)
        tvFullName = findViewById(R.id.tvFullName)
        tvEmail = findViewById(R.id.tvEmail)
        tvPhone = findViewById(R.id.tvPhone)
        btnLogout = findViewById(R.id.btnLogout)
        btnBack = findViewById(R.id.btnBack)
        btnEditProfile = findViewById(R.id.btnEditProfile) // TAMBAH INI
    }

    private fun setupUserInfo() {
        val currentUser = auth.currentUser
        currentUser?.let { user ->
            // Get additional user data from Firestore
            getUserDataFromFirestore(user.uid)

            // Set basic info from Auth
            val displayName = user.displayName ?: user.email?.split("@")?.get(0) ?: "User"
            tvFullName.text = displayName
            tvEmail.text = user.email ?: "No email"
        } ?: run {
            // Jika user null, redirect ke login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun getUserDataFromFirestore(userId: String) {
        db.collection("users")
            .document(userId)
            .get()
            .addOnSuccessListener { document ->
                if (document != null && document.exists()) {
                    // Get phone number from Firestore
                    val phone = document.getString("phone") ?: "Not set"
                    val fullName = document.getString("fullName") ?: tvFullName.text.toString()

                    // Update views with Firestore data
                    tvPhone.text = phone
                    tvFullName.text = fullName
                } else {
                    tvPhone.text = "Not set"
                }
            }
            .addOnFailureListener { e ->
                println("Error getting user data: $e")
                tvPhone.text = "Error loading"
            }
    }

    private fun setupClickListeners() {
        btnLogout.setOnClickListener {
            logoutUser()
        }

        btnBack.setOnClickListener {
            onBackPressed()
        }

        // TAMBAH CLICK LISTENER UNTUK EDIT PROFIL
        btnEditProfile.setOnClickListener {
            editProfile()
        }
    }

    private fun editProfile() {
        // Tampilkan pesan bahwa fitur edit profil akan datang
        Toast.makeText(this, "Fitur Edit Profil akan segera hadir!", Toast.LENGTH_SHORT).show()

        // Atau bisa diarahkan ke activity EditProfile jika sudah dibuat
        // val intent = Intent(this, EditProfileActivity::class.java)
        // startActivity(intent)
    }

    private fun logoutUser() {
        auth.signOut()
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}